package org.polyfrost.polyweather.mixin.client;

//? if >=26.2 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.multiplayer.ClientLevel;
//?} else if >=1.21.4 {
/*import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.WeatherEffectRenderer;
*///?} elif >1.8.9 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
*///?} else {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.biome.source.BiomeSource;
*///?}
import net.minecraft.world.level.biome.Biome;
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
public class Mixin_AllowWeatherEverywhere {
    //? if >1.8.9 {
    //? if >=1.21.4 {
    @ModifyReturnValue(method = "getPrecipitationAt", at = @At("RETURN"))
    private Biome.Precipitation polyweather$changeWeather(Biome.Precipitation original) {
    //?} else {
    /*@WrapOperation(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"))
    private Biome.Precipitation polyweather$inline$changeWeather(Biome instance, BlockPos pos, Operation<Biome.Precipitation> original) {
    *///?}
        if (PolyWeatherConfig.isEnabled()) {
            if (ClientWeatherManager.isSnowy()) {
                return Biome.Precipitation.SNOW;
            } else if (ClientWeatherManager.isRainy()) {
                return Biome.Precipitation.RAIN;
            } else {
                return Biome.Precipitation.NONE;
            }
        }

        return original/*? if <1.21.4 {*//*.call(instance, pos) *//*?}*/;
    }
    //?}

    //? if <1.21.4 {
    /*@WrapOperation(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;hasPrecipitation()Z"))
    private boolean polyweather$inline$allowWeatherEverywhere(Biome instance, Operation<Boolean> original) {
        if (PolyWeatherConfig.isEnabled()) {
            return true;
        }

        return original.call(instance);
    }
    *///?}

    //? if =1.8.9 {
    /*@WrapOperation(method = "renderSnowAndRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/biome/source/BiomeSource;adjustTemperatureForHeight(FI)F"))
    private float polyweather$inline$changeWeather(BiomeSource instance, float temperature, int height, Operation<Float> original) {
        if (PolyWeatherConfig.isEnabled()) {
            return ClientWeatherManager.isSnowy() ? 0.0F : 0.15F;
        }

        return original.call(instance, temperature, height);
    }
    *///?}

    // tickRain only runs for rain while the mod is on, see Mixin_CancelGroundParticles.
    // without the mod's sounds, it follows the server's rain, see Mixin_WeatherSound
    //? if =1.8.9 {
    /*@ModifyExpressionValue(method = "tickRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;hasPrecipitation()Z"))
    private boolean polyweather$splashInDryBiomes(boolean original) {
        return (PolyWeatherConfig.isEnabled() && PolyWeatherConfig.getEnableSounds()) || original;
    }

    @ModifyExpressionValue(method = "tickRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;getTemperature(Lnet/minecraft/core/BlockPos;)F"))
    private float polyweather$splashInSnowyBiomes(float original) {
        return PolyWeatherConfig.isEnabled() && PolyWeatherConfig.getEnableSounds() ? 0.15F : original;
    }
    *///?} elif <1.21.4 {
    /*@ModifyExpressionValue(method = "tickRain", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;"))
    private Biome.Precipitation polyweather$splashEverywhere(Biome.Precipitation original) {
        return PolyWeatherConfig.isEnabled() && PolyWeatherConfig.getEnableSounds() ? Biome.Precipitation.RAIN : original;
    }
    *///?}
}
