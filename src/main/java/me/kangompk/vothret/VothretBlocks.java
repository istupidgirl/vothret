package me.kangompk.vothret;

import me.kangompk.vothret.block.UndergroundGlowMyceliumBlock;
import me.kangompk.vothret.block.UndergroundMyceliumBlock;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class VothretBlocks {
    public static final Block STONE_MYCELIUM = register(
            new UndergroundMyceliumBlock(AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.PURPLE).ticksRandomly()),
            "stone_mycelium", true);
    public static final Block DEEPSLATE_MYCELIUM = register(
            new UndergroundMyceliumBlock(AbstractBlock.Settings.copy(Blocks.DEEPSLATE).mapColor(MapColor.PURPLE).ticksRandomly()),
            "deepslate_mycelium", true);

    public static final Block GLOW_MUSHROOM = register(
            new MushroomPlantBlock(VothretConfiguredFeatures.HUGE_GLOW_MUSHROOM, AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM)
                    .mapColor(MapColor.TEAL).luminance((state) -> 14)
            ),
            "glow_mushroom", true);

    public static final Block GLOW_MUSHROOM_BLOCK = register(
            new MushroomBlock(AbstractBlock.Settings.copy(Blocks.BROWN_MUSHROOM_BLOCK)
                    .mapColor(MapColor.TEAL).luminance((state) -> 14)
            ),
            "glow_mushroom_block", true);

    public static final Block STONE_GLOW_MYCELIUM= register(
            new UndergroundGlowMyceliumBlock(AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.TEAL).ticksRandomly()),
            "stone_glow_mycelium", true);

    public static final Block DEEPSLATE_GLOW_MYCELIUM = register(
            new UndergroundGlowMyceliumBlock(AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.TEAL).ticksRandomly()),
            "deepslate_glow_mycelium", true);

    public static Block register(Block block, String name, boolean shouldRegisterItem) {
        Identifier id = Identifier.of(Vothret.MOD_ID, name);

        if (shouldRegisterItem) {
            BlockItem blockItem = new BlockItem(block, new Item.Settings());
            Registry.register(Registries.ITEM, id, blockItem);
        }

        return Registry.register(Registries.BLOCK, id, block);
    }

    public static void initialize() {}
}
