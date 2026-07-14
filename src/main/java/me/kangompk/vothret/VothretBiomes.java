package me.kangompk.vothret;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;

public class VothretBiomes {
    public static final ResourceKey<Biome> MUSHROOM_CAVES = register("mushroom_caves");
    public static final ResourceKey<Biome> GLOW_MUSHROOM_CAVES = register("glow_mushroom_caves");

    private static ResourceKey<Biome> register(String name)
    {
        return ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, name));
    }
}
