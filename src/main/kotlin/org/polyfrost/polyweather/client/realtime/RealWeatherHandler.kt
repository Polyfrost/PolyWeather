package org.polyfrost.polyweather.client.realtime

import com.google.gson.JsonObject
import org.apache.logging.log4j.LogManager
import org.polyfrost.oneconfig.api.event.v1.eventHandler
import org.polyfrost.oneconfig.api.event.v1.events.TickEvent
import org.polyfrost.oneconfig.utils.v1.JsonUtils
import org.polyfrost.oneconfig.utils.v1.dsl.runAsync
import org.polyfrost.polyweather.client.PolyWeatherConfig
import org.polyfrost.polyweather.currentHour
import org.polyfrost.polyweather.currentTime
import org.polyfrost.polyweather.interpolate
import org.polyfrost.polyweather.nextHour
import org.polyfrost.polyweather.util.WMOCode
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean

object RealWeatherHandler {
    private val logger = LogManager.getLogger(RealWeatherHandler::class.java)

    private const val MIN_RETRY_SECONDS = 60L
    private const val MAX_RETRY_SECONDS = 900L

    private val data = ConcurrentHashMap<Instant, WMOCode>()

    // Stops two off-thread populates from overlapping
    private val populating = AtomicBoolean()

    @Volatile
    private var retryAfter = Instant.MIN

    @Volatile
    private var retryDelaySeconds = MIN_RETRY_SECONDS

    // renderers read these for every rain column, so they are only recomputed once per tick
    var rainStrength = 0f
        private set

    var thunderStrength = 0f
        private set

    var isSnowy = false
        private set

    val isRainy: Boolean
        get() = rainStrength > 0.05

    val isStormy: Boolean
        get() = thunderStrength > 0.05

    private val isActive: Boolean
        get() = PolyWeatherConfig.isEnabled && PolyWeatherConfig.isIrlWeather

    fun initialize() {
        var tickCount = 0
        eventHandler<TickEvent.Start> {
            // the config screen shows the IRL weather even while the mod is off
            if (PolyWeatherConfig.isIrlWeather) {
                updateCurrentWeather()
            }

            if (!isActive) {
                tickCount = 0
                return@eventHandler
            }

            // Only check once every 1200 ticks (1 minute)
            if (tickCount++ % 1200 != 0) {
                return@eventHandler
            }

            runAsync {
                populate()
            }
        }
    }

    private fun updateCurrentWeather() {
        val currentCode = data[currentHour]
        val nextCode = data[nextHour]
        isSnowy = currentCode?.snow ?: false

        if (currentCode == null || nextCode == null) {
            rainStrength = 0f
            thunderStrength = 0f
            return
        }

        val time = currentTime
        rainStrength = interpolate(currentCode.rainStrength, nextCode.rainStrength, time)
        thunderStrength = interpolate(currentCode.thunderStrength, nextCode.thunderStrength, time)
    }

    private fun populate() {
        if (!populating.compareAndSet(false, true)) {
            return
        }

        try {
            // checked here because another populate may have finished since this one was started
            if (!isActive || data.containsKey(nextHour) || Instant.now().isBefore(retryAfter)) {
                return
            }

            val longitudeLatitude = obtainLongitudeLatitude()
            if (longitudeLatitude == null) {
                backOff()
                return
            }

            // the player may have turned it off in the meantime
            if (!isActive) {
                return
            }

            val (longitude, latitude) = longitudeLatitude

            val weatherCodes = obtainHourlyWeatherCodes(longitude, latitude)
            if (nextHour !in weatherCodes) {
                backOff()
                return
            }

            data.putAll(weatherCodes)
            retryDelaySeconds = MIN_RETRY_SECONDS
        } finally {
            populating.set(false)
        }
    }

    private fun backOff() {
        retryAfter = Instant.now().plusSeconds(retryDelaySeconds)
        logger.warn("Failed to populate the weather forecast, retrying in {} seconds", retryDelaySeconds)
        retryDelaySeconds = (retryDelaySeconds * 2).coerceAtMost(MAX_RETRY_SECONDS)
    }

    private fun obtainLongitudeLatitude(): Pair<Double, Double>? {
        val json = JsonUtils.parseFromUrl("http://ip-api.com/json") as? JsonObject
        if (json == null) {
            logger.error("Failed to obtain JSON from ip-api.com")
            return null
        }

        if (!json.has("lat") || !json.has("lon")) {
            logger.error("ip-api.com did not return longitude and latitude values")
            return null
        }

        try {
            val longitude = json.get("lon").asDouble
            val latitude = json.get("lat").asDouble
            return Pair(longitude, latitude)
        } catch (_: Exception) {
            // the exception's message can contain the player's location
            logger.error("Failed to obtain latitude and longitude from ip-api.com JSON")
            return null
        }
    }

    private fun obtainHourlyWeatherCodes(longitude: Double, latitude: Double): Map<Instant, WMOCode> {
        // UTC so the returned timestamps match the instants used to look them up
        val json = JsonUtils.parseFromUrl("https://api.open-meteo.com/v1/forecast?latitude=$latitude&longitude=$longitude&hourly=weathercode&timezone=UTC") as? JsonObject
        if (json == null) {
            logger.error("Failed to obtain JSON from open-meteo.com")
            return emptyMap()
        }

        try {
            val hourly = json.getAsJsonObject("hourly")
            val time = hourly?.getAsJsonArray("time")
            val weatherCode = hourly?.getAsJsonArray("weathercode")
            if (time == null || weatherCode == null || time.size() != weatherCode.size()) {
                logger.error("open-meteo.com did not return an hourly forecast")
                return emptyMap()
            }

            val weatherCodes = mutableMapOf<Instant, WMOCode>()
            for (i in 0 until time.size()) {
                val value = time.get(i).asString
                val code = WMOCode.fromCode(weatherCode.get(i).asInt)
                weatherCodes[LocalDateTime.parse(value).toInstant(ZoneOffset.UTC)] = code
            }
            return weatherCodes
        } catch (_: Exception) {
            // the exception's message can contain parts of the response, which has the player's location
            logger.error("Failed to parse the hourly forecast from open-meteo.com")
            return emptyMap()
        }
    }
}
