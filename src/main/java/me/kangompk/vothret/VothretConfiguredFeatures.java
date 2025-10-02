package me.kangompk.vothret;

import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.ConfiguredFeature;

public class VothretConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> STONE_PATCH_BONEMEAL
            = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Vothret.MOD_ID, "mushroom_caves/stone_patch_bonemeal"));

    public static final RegistryKey<ConfiguredFeature<?, ?>> DEEPSLATE_PATCH_BONEMEAL
            = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Vothret.MOD_ID, "mushroom_caves/deepslate_patch_bonemeal"));

    public static final RegistryKey<ConfiguredFeature<?, ?>> HUGE_GLOW_MUSHROOM
            = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Vothret.MOD_ID, "glow_mushroom_caves/huge_glow_mushroom"));

    public static final RegistryKey<ConfiguredFeature<?, ?>> GLOW_STONE_PATCH_BONEMEAL
            = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Vothret.MOD_ID, "glow_mushroom_caves/stone_patch_bonemeal"));

    public static final RegistryKey<ConfiguredFeature<?, ?>> GLOW_DEEPSLATE_PATCH_BONEMEAL
            = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Vothret.MOD_ID, "glow_mushroom_caves/deepslate_patch_bonemeal"));
}
