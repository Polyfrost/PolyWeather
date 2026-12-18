package org.polyfrost.polyweather.mixin.client;

//? if <1.21.11 {
/*import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
*///?}
//? if =1.21.1
//import net.minecraft.client.DeltaTracker;
//? if >1.8.9 {
import net.minecraft.client.renderer.GameRenderer;
//?} else
//import net.minecraft.client.render.GameRenderer;
//? if <1.21.11
//import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Only rendering sees the overridden weather. Ticks, world setup and other client gameplay keep the server's weather,
 * or they disagree with the server or cache the override. Mods can nest world renders, so the flag is restored, not cleared.
 */
@Mixin(GameRenderer.class)
public class Mixin_OverrideWeatherWhileRendering {
    //? if =1.21.1 {
    /*@WrapMethod(method = "renderLevel")
    private void overrideWeather(DeltaTracker deltaTracker, Operation<Void> original) {
        boolean previous = ClientWeatherManager.overrideWeather;
        ClientWeatherManager.overrideWeather = true;
        try {
            original.call(deltaTracker);
        } finally {
            ClientWeatherManager.overrideWeather = previous;
        }
    }
    *///?} elif =1.8.9 {
    /*@WrapMethod(method = "renderWorld")
    private void overrideWeather(float delta, long timeLimit, Operation<Void> original) {
        boolean previous = ClientWeatherManager.overrideWeather;
        ClientWeatherManager.overrideWeather = true;
        try {
            original.call(delta, timeLimit);
        } finally {
            ClientWeatherManager.overrideWeather = previous;
        }
    }
    *///?}
}
