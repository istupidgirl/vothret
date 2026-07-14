package me.kangompk.vothret;

import me.kangompk.vothret.block.UndergroundGlowMyceliumBlock;
import me.kangompk.vothret.block.UndergroundMyceliumBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.MushroomBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class VothretBlocks {
    public static final Block STONE_MYCELIUM = register("stone_mycelium", UndergroundMyceliumBlock::new,
            BlockBehaviour.Properties.ofLegacyCopy(Blocks.STONE).mapColor(MapColor.COLOR_PURPLE).randomTicks(), true);

    public static final Block DEEPSLATE_MYCELIUM = register("deepslate_mycelium", UndergroundMyceliumBlock::new,
            BlockBehaviour.Properties.ofLegacyCopy(Blocks.DEEPSLATE).mapColor(MapColor.COLOR_PURPLE).randomTicks(), true);

    public static final Block GLOW_MUSHROOM = register("glow_mushroom",
            (settings) -> new MushroomBlock(VothretConfiguredFeatures.HUGE_GLOW_MUSHROOM, settings),
            BlockBehaviour.Properties.ofLegacyCopy(Blocks.BROWN_MUSHROOM)
                    .mapColor(MapColor.COLOR_CYAN).lightLevel((state) -> 14), true);

    public static final Block GLOW_MUSHROOM_BLOCK = register("glow_mushroom_block", HugeMushroomBlock::new,
            BlockBehaviour.Properties.ofLegacyCopy(Blocks.BROWN_MUSHROOM_BLOCK)
                    .mapColor(MapColor.COLOR_CYAN).lightLevel((state) -> 14), true);

    public static final Block STONE_GLOW_MYCELIUM= register("stone_glow_mycelium", UndergroundGlowMyceliumBlock::new,
            BlockBehaviour.Properties.ofLegacyCopy(Blocks.STONE).mapColor(MapColor.COLOR_CYAN).randomTicks(), true);

    public static final Block DEEPSLATE_GLOW_MYCELIUM = register("deepslate_glow_mycelium", UndergroundGlowMyceliumBlock::new,
            BlockBehaviour.Properties.ofLegacyCopy(Blocks.STONE).mapColor(MapColor.COLOR_CYAN).randomTicks(), true);

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties settings, boolean shouldRegisterItem) {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(settings.setId(blockKey));

        if (shouldRegisterItem) {
            ResourceKey<Item> itemKey = keyOfItem(name);

            BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }

        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, name));
    }

    public static void initialize() {}
}
