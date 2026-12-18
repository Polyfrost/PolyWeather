package org.polyfrost.polyweather.mixin.client;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.11 {
/*import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
*///?}

/**
 * Client gameplay (Riptide, entity wetness, mob AI) runs in the client tick and must see the server's weather,
 * or it disagrees with the server. Only rendering sees the overridden weather.
 */
@Mixin(Minecraft.class)
public class Mixin_ServerWeatherDuringTick {
    //? if <1.21.11 {
    /*@Inject(method = "tick", at = @At("HEAD"))
    private void useServerWeather(CallbackInfo ci) {
        ClientWeatherManager.useServerWeather = true;
    }

    @Inject(method = "tick", at = @At("RETURN"))
    private void useOverriddenWeather(CallbackInfo ci) {
        ClientWeatherManager.useServerWeather = false;
    }
    *///?}
}
