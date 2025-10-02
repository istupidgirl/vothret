package me.kangompk.vothret;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class VothretItemGroup {
    public static final ItemGroup ITEM_GROUP = Registry.register(
            Registries.ITEM_GROUP, Identifier.of(Vothret.MOD_ID, "item_group"), FabricItemGroup.builder()
                    .icon(() -> new ItemStack(VothretBlocks.STONE_MYCELIUM))
                    .displayName(Text.translatable("itemGroup.vothret.item_group"))
                    .entries((displayContext, entries) -> {
                        entries.add(VothretBlocks.STONE_MYCELIUM);
                        entries.add(VothretBlocks.DEEPSLATE_MYCELIUM);
                        entries.add(VothretBlocks.GLOW_MUSHROOM);
                        entries.add(VothretBlocks.GLOW_MUSHROOM_BLOCK);
                        entries.add(VothretBlocks.STONE_GLOW_MYCELIUM);
                        entries.add(VothretBlocks.DEEPSLATE_GLOW_MYCELIUM);
                    })
                    .build());

    public static void initialize() {}
}
