package org.polyfrost.polyweather.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
//? if >=26.2 {
import net.minecraft.client.multiplayer.ClientLevel;
//?} else if >=1.21.4 {
/*import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.server.level.ParticleStatus;
*///?} elif >1.8.9 {
/*import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
*///?} else {
/*import net.minecraft.client.renderer.GameRenderer;
*///?}
import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.polyfrost.polyweather.client.PolyWeatherConfig;
import org.spongepowered.asm.mixin.Mixin;

//? if >=26.2 {
@Mixin(ClientLevel.class)
//?} else if >=1.21.4 {
/*@Mixin(WeatherEffectRenderer.class)
*///?} elif >1.8.9 {
/*@Mixin(LevelRenderer.class)
*///?} else
//@Mixin(GameRenderer.class)
public class Mixin_CancelGroundParticles {
    @WrapMethod(method = /*? if >=26.2 {*/ "tickWeatherEffects" /*?} else if >=1.21.4 {*/ /*"tickRainParticles" *//*?} else {*/ /*"tickRain" *//*?}*/)
    private void polyweather$cancelGroundParticles(/*? if >=1.21.4 <26.2 {*/ /*ClientLevel level, Camera camera, int ticks, ParticleStatus particleStatus, int rainDistance, *//*?} elif >1.8.9 <1.21.4 {*/ /*Camera camera, *//*?}*/ Operation<Void> original) {
        if (PolyWeatherConfig.isEnabled() && (!ClientWeatherManager.isRainy() || ClientWeatherManager.isSnowy())) {
            return;
        }

        original.call(/*? if >=1.21.4 <26.2 {*/ /*level, camera, ticks, particleStatus, rainDistance *//*?} elif >1.8.9 <1.21.4 {*/ /*camera *//*?}*/);
    }
}
