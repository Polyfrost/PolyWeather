package org.polyfrost.polyweather.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
//? if >=1.21.4 <26.2 {
/*import net.minecraft.client.renderer.WeatherEffectRenderer;
*///?} elif <1.21.4 >1.8.9 {
/*import net.minecraft.client.renderer.LevelRenderer;
*///?} elif =1.8.9 {
/*import net.minecraft.client.render.GameRenderer;
*///?}
import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.polyfrost.polyweather.client.PolyWeatherConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if >=26.2 {
@Mixin(ClientLevel.class)
//?} else if >=1.21.4 {
/*@Mixin(WeatherEffectRenderer.class)
*///?} elif >1.8.9 {
/*@Mixin(LevelRenderer.class)
*///?} else
//@Mixin(GameRenderer.class)
public class Mixin_WeatherSound {
    @WrapOperation(method = /*? if >=26.2 {*/ "tickWeatherEffects" /*?} else if >=1.21.4 {*/ /*"tickRainParticles" *//*?} else {*/ /*"tickRain" *//*?}*/, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"))
    private float modifyPrecipitationSoundStrength(ClientLevel instance, float delta, Operation<Float> original) {
        //? if <1.21.11 {
        /*// The world getter now returns the override too, so falling through
        // when sounds are disabled would no longer suppress local rain sounds.
        if (PolyWeatherConfig.isEnabled()) {
            return PolyWeatherConfig.getEnableSounds() ? ClientWeatherManager.getPrecipitationStrength(delta) : 0.0F;
        }
        *///?} else {
        if (PolyWeatherConfig.isEnabled() && PolyWeatherConfig.getEnableSounds()) {
            return ClientWeatherManager.getPrecipitationStrength(delta);
        }
        //?}

        return original.call(instance, delta);
    }
}
