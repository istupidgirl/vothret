package me.kangompk.vothret;

import com.mojang.datafixers.util.Pair;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.source.util.MultiNoiseUtil;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class VothretRegion extends Region {
    public VothretRegion(Identifier name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<MultiNoiseUtil.NoiseHypercube, RegistryKey<Biome>>> mapper) {
        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.span(
                        ParameterUtils.Temperature.NEUTRAL, ParameterUtils.Temperature.HOT
                ))
                .depth(ParameterUtils.Depth.UNDERGROUND)
                .build()
                .forEach(point -> builder.add(point, VothretBiomes.MUSHROOM_CAVES));

        new ParameterUtils.ParameterPointListBuilder()
                .temperature(ParameterUtils.Temperature.span(
                        ParameterUtils.Temperature.ICY, ParameterUtils.Temperature.COOL
                ))
                .depth(ParameterUtils.Depth.UNDERGROUND)
                .build()
                .forEach(point -> builder.add(point, VothretBiomes.GLOW_MUSHROOM_CAVES));

        builder.build().forEach(mapper);
    }
}
