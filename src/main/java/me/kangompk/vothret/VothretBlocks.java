package me.kangompk.vothret;

import me.kangompk.vothret.block.UndergroundGlowMyceliumBlock;
import me.kangompk.vothret.block.UndergroundMyceliumBlock;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class VothretBlocks {
    public static final Block STONE_MYCELIUM = register("stone_mycelium", UndergroundMyceliumBlock::new,
            AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.PURPLE).ticksRandomly(), true);

    public static final Block DEEPSLATE_MYCELIUM = register("deepslate_mycelium", UndergroundMyceliumBlock::new,
            AbstractBlock.Settings.copy(Blocks.DEEPSLATE).mapColor(MapColor.PURPLE).ticksRandomly(), true);

    public static final Block GLOW_MUSHROOM = register("glow_mushroom",
            (settings) -> new MushroomPlantBlock(VothretConfiguredFeatures.HUGE_GLOW_MUSHROOM, settings),
            AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM)
                    .mapColor(MapColor.TEAL).luminance((state) -> 14), true);

    public static final Block GLOW_MUSHROOM_BLOCK = register("glow_mushroom_block", MushroomBlock::new,
            AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM_BLOCK)
                    .mapColor(MapColor.TEAL).luminance((state) -> 14), true);

    public static final Block STONE_GLOW_MYCELIUM= register("stone_glow_mycelium", UndergroundGlowMyceliumBlock::new,
            AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.TEAL).ticksRandomly(), true);

    public static final Block DEEPSLATE_GLOW_MYCELIUM = register("deepslate_glow_mycelium", UndergroundGlowMyceliumBlock::new,
            AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.TEAL).ticksRandomly(), true);

    private static Block register(String name, Function<AbstractBlock.Settings, Block> blockFactory, AbstractBlock.Settings settings, boolean shouldRegisterItem) {
        RegistryKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.registryKey(blockKey));

        if (shouldRegisterItem) {
            RegistryKey<Item> itemKey = keyOfItem(name);

            BlockItem blockItem = new BlockItem(block, new Item.Settings().registryKey(itemKey).useBlockPrefixedTranslationKey());
            Registry.register(Registries.ITEM, itemKey, blockItem);
        }

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static RegistryKey<Block> keyOfBlock(String name) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(Vothret.MOD_ID, name));
    }

    private static RegistryKey<Item> keyOfItem(String name) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Vothret.MOD_ID, name));
    }

    public static void initialize() {}
}
