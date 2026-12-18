package org.polyfrost.polyweather.mixin.client;

//? if >1.8.9 {
import net.minecraft.client.renderer.GameRenderer;
//?} else
//import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.11 {
/*import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

/**
 * Only rendering sees the overridden weather. Ticks, world setup and other client gameplay keep the server's weather,
 * or they disagree with the server or cache the override.
 */
@Mixin(GameRenderer.class)
public class Mixin_OverrideWeatherWhileRendering {
    //? if <1.21.11 {
    /*@Inject(method = /^? if >1.8.9 {^/ "renderLevel" /^?} else {^/ /^"renderWorld" ^//^?}^/, at = @At("HEAD"))
    private void startOverride(CallbackInfo ci) {
        ClientWeatherManager.overrideWeather = true;
    }

    @Inject(method = /^? if >1.8.9 {^/ "renderLevel" /^?} else {^/ /^"renderWorld" ^//^?}^/, at = @At("RETURN"))
    private void stopOverride(CallbackInfo ci) {
        ClientWeatherManager.overrideWeather = false;
    }
    *///?}
}
