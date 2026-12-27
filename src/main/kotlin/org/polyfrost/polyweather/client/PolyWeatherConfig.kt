package org.polyfrost.polyweather.client

import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.Property
import org.polyfrost.oneconfig.api.config.v1.annotations.Checkbox
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch
import org.polyfrost.polyweather.PolyWeatherConstants
import org.polyfrost.polyweather.util.WeatherType

object PolyWeatherConfig : Config("${PolyWeatherConstants.ID}.json", "/assets/polyweather/polyweather_dark.svg", PolyWeatherConstants.NAME, Category.QOL) {
    @Switch(
        title = "polyweather.config.enabled",
        description = "polyweather.config.enabled.description",
        category = "polyweather.config.category.weather"
    )
    @JvmStatic
    var isEnabled = false

    @Dropdown(
        title = "polyweather.config.weather",
        options = ["polyweather.config.weather.option.clear", "polyweather.config.weather.option.rain", "polyweather.config.weather.option.storm", "polyweather.config.weather.option.snow"],
        category = "polyweather.config.category.weather"
    )
    var weather = 0

    val weatherType: WeatherType
        get() = WeatherType.from(weather)

    @Checkbox(
        title = "polyweather.config.irl-weather",
        category = "polyweather.config.category.weather"
    )
    var isIrlWeather = false

    @Switch(
        title = "polyweather.config.enable-sounds",
        description = "polyweather.config.enable-sounds.description",
        category = "polyweather.config.category.weather"
    )
    @JvmStatic
    var enableSounds = true

    @Slider(
        title = "polyweather.config.rain-strength",
        min = 0f,
        max = 1f,
        step = 0.1f,
        category = "polyweather.config.category.weather"
    )
    var rainStrength = 1f

    @Slider(
        title = "polyweather.config.snow-strength",
        min = 0f,
        max = 1f,
        step = 0.1f,
        category = "polyweather.config.category.weather"
    )
    var snowStrength = 1f

    @Slider(
        title = "polyweather.config.thunder-strength",
        min = 0f,
        max = 1f,
        step = 0.1f,
        category = "polyweather.config.category.weather"
    )
    var thunderStrength = 1f

    init {
        addDependency("weather", "IRL Weather") { if (isIrlWeather) Property.Display.DISABLED else Property.Display.SHOWN }
        addDependency("rainStrength", "Not Snowing") { if (ClientWeatherManager.isRainy && !ClientWeatherManager.isSnowy) Property.Display.SHOWN else Property.Display.DISABLED }
        addDependency("snowStrength", "Snowing") { if (ClientWeatherManager.isSnowy) Property.Display.SHOWN else Property.Display.DISABLED }
        addDependency("thunderStrength", "Thundering") { if (ClientWeatherManager.isStormy) Property.Display.SHOWN else Property.Display.DISABLED }
    }
}
