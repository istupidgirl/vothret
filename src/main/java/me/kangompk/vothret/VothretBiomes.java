package me.kangompk.vothret;

import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public class VothretBiomes {
    public static final RegistryKey<Biome> MUSHROOM_CAVES = register("mushroom_caves");
    public static final RegistryKey<Biome> GLOW_MUSHROOM_CAVES = register("glow_mushroom_caves");

    private static RegistryKey<Biome> register(String name)
    {
        return RegistryKey.of(RegistryKeys.BIOME, Identifier.of(Vothret.MOD_ID, name));
    }
}
