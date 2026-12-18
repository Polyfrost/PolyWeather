package org.polyfrost.polyweather.mixin.client;

//? if >1.8.9 {
import net.minecraft.world.entity.Entity;
//?} else
//import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
//? if =1.21.1 {
/*import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
*///?}

/**
 * Gameplay rain checks (Riptide, arrow fire, etc.) must use the server's weather, or the client disagrees with the server.
 */
@Mixin(Entity.class)
public class Mixin_ServerRainForEntities {
    //? if =1.21.1 {
    /*@Inject(method = "isInRain", at = @At("HEAD"))
    private void useServerWeather(CallbackInfoReturnable<Boolean> cir) {
        ClientWeatherManager.useServerWeather = true;
    }

    @Inject(method = "isInRain", at = @At("RETURN"))
    private void restoreWeather(CallbackInfoReturnable<Boolean> cir) {
        ClientWeatherManager.useServerWeather = false;
    }
    *///?}
}
