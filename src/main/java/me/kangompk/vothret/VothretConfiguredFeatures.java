package me.kangompk.vothret;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class VothretConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> STONE_PATCH_BONEMEAL
            = ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, "mushroom_caves/stone_patch_bonemeal"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> DEEPSLATE_PATCH_BONEMEAL
            = ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, "mushroom_caves/deepslate_patch_bonemeal"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> HUGE_GLOW_MUSHROOM
            = ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, "glow_mushroom_caves/huge_glow_mushroom"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> GLOW_STONE_PATCH_BONEMEAL
            = ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, "glow_mushroom_caves/stone_patch_bonemeal"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> GLOW_DEEPSLATE_PATCH_BONEMEAL
            = ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, "glow_mushroom_caves/deepslate_patch_bonemeal"));
}
