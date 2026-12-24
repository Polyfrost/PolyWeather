package org.polyfrost.polyweather.client

import org.polyfrost.polyweather.client.realtime.RealWeatherHandler
import org.polyfrost.polyweather.util.WeatherType

object ClientWeatherManager {
    @JvmStatic val isRainy: Boolean get() = if (PolyWeatherConfig.isIrlWeather) RealWeatherHandler.isRainy else PolyWeatherConfig.weatherType != WeatherType.CLEAR

    @JvmStatic val isStormy: Boolean get() = if (PolyWeatherConfig.isIrlWeather) RealWeatherHandler.isStormy else PolyWeatherConfig.weatherType == WeatherType.STORM

    @JvmStatic val isSnowy: Boolean get() = if (PolyWeatherConfig.isIrlWeather) RealWeatherHandler.isSnowy else PolyWeatherConfig.weatherType == WeatherType.SNOW

    private val rainStrength: Float get() = if (PolyWeatherConfig.isIrlWeather) RealWeatherHandler.rainStrength else PolyWeatherConfig.rainStrength
    private val snowStrength: Float get() = if (PolyWeatherConfig.isIrlWeather) RealWeatherHandler.rainStrength else PolyWeatherConfig.snowStrength
    private val stormStrength: Float get() = if (PolyWeatherConfig.isIrlWeather) RealWeatherHandler.thunderStrength else PolyWeatherConfig.thunderStrength

    /** True while the world renders; client level rain/thunder getters return the chosen weather only then. */
    @JvmField var overrideWeather = false

    private var prevRainStrength = 0f
    private var prevSnowStrength = 0f
    private var prevStormStrength = 0f

    @JvmStatic
    fun getRainLevelStrength(delta: Float): Float {
        if (!isRainy) {
            prevRainStrength = 0f
            return 0f
        }

        prevRainStrength = lerp(prevRainStrength, rainStrength, delta)
        return prevRainStrength
    }

    @JvmStatic
    fun getSnowStrength(delta: Float): Float {
        if (!isSnowy) {
            prevSnowStrength = 0f
            return 0f
        }

        prevSnowStrength = lerp(prevSnowStrength, snowStrength, delta)
        return prevSnowStrength
    }

    @JvmStatic
    fun getPrecipitationStrength(delta: Float): Float {
        //? if <1.21.11 {
        /*// World weather is queried by many renderers. A read must not advance
        // interpolation, and a partial tick of zero must still report weather.
        return when {
            isSnowy -> snowStrength
            isRainy -> rainStrength
            else -> 0f
        }.coerceIn(0f, 1f)
        *///?} else {
        return when {
            isSnowy -> getSnowStrength(delta)
            isRainy -> getRainLevelStrength(delta)
            else -> 0f
        }
        //?}
    }

    @JvmStatic
    fun getStormStrength(delta: Float): Float {
        //? if <1.21.11 {
        /*return if (isStormy) stormStrength.coerceIn(0f, 1f) else 0f
        *///?} else {
        if (!isStormy) {
            prevStormStrength = 0f
            return 0f
        }

        prevStormStrength = lerp(prevStormStrength, stormStrength, delta)
        return prevStormStrength
        //?}
    }

    private fun lerp(a: Float, b: Float, delta: Float): Float {
        return a + (b - a) * delta
    }
}
