package org.polyfrost.polyweather.mixin.client;

//? if >=1.21.11 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.attribute.WeatherAttributes;
import net.minecraft.world.level.Level;
//?} else {
/*import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
*///?}
import org.polyfrost.polyweather.client.ClientWeatherManager;
import org.polyfrost.polyweather.client.PolyWeatherConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if >=1.21.11 {
@Mixin(WeatherAttributes.WeatherAccess.class)
//?} else
//@Mixin(Level.class)
public /*? if >=1.21.11 {*/ interface /*?} else {*//* class *//*?}*/ Mixin_FixWorldColors {
    //? if >=1.21.11 {
    @ModifyReturnValue(method = "from", at = @At("RETURN"))
    private static WeatherAttributes.WeatherAccess polyweather$modifyWeather(WeatherAttributes.WeatherAccess original, Level level) {
        if (!level.isClientSide()) return original;
        return new WeatherAttributes.WeatherAccess() {
            @Override
            public float rainLevel() {
                if (!PolyWeatherConfig.isEnabled()) return original.rainLevel();
                return ClientWeatherManager.getPrecipitationStrength(1.0f);
            }

            @Override
            public float thunderLevel() {
                if (!PolyWeatherConfig.isEnabled()) return original.thunderLevel();
                return ClientWeatherManager.getStormStrength(1.0f);
            }
        };
    }
    //?} else {
    /*// Override the client world query itself so every render-time consumer (including custom
    // skies and shader uniforms) observes the same weather.
    @Inject(method = "getRainLevel", at = @At("HEAD"), cancellable = true)
    private void polyweather$modifyClientRain(float delta, CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientLevel && PolyWeatherConfig.isEnabled() && ClientWeatherManager.overrideWeather) {
            cir.setReturnValue(ClientWeatherManager.getPrecipitationStrength(delta));
        }
    }

    @Inject(method = "getThunderLevel", at = @At("HEAD"), cancellable = true)
    private void polyweather$modifyClientThunder(float delta, CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientLevel && PolyWeatherConfig.isEnabled() && ClientWeatherManager.overrideWeather) {
            cir.setReturnValue(ClientWeatherManager.getStormStrength(delta));
        }
    }
    *///?}
}
