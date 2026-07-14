package me.kangompk.vothret;


import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class VothretItemGroup {
    public static final CreativeModeTab ITEM_GROUP = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Vothret.MOD_ID, "item_group"), FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(VothretBlocks.STONE_MYCELIUM))
                    .title(Component.translatable("itemGroup.vothret.item_group"))
                    .displayItems((displayContext, entries) -> {
                        entries.accept(VothretBlocks.STONE_MYCELIUM);
                        entries.accept(VothretBlocks.DEEPSLATE_MYCELIUM);
                        entries.accept(VothretBlocks.GLOW_MUSHROOM);
                        entries.accept(VothretBlocks.GLOW_MUSHROOM_BLOCK);
                        entries.accept(VothretBlocks.STONE_GLOW_MYCELIUM);
                        entries.accept(VothretBlocks.DEEPSLATE_GLOW_MYCELIUM);
                    })
                    .build());

    public static void initialize() {}
}
