package me.kangompk.vothret;

import me.kangompk.vothret.config.VothretConfig;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class Vothret implements ModInitializer, TerraBlenderApi {
	public static final String MOD_ID = "vothret";
	public static VothretConfig config;

	@Override
	public void onInitialize() {
		VothretBlocks.initialize();
		VothretItemGroup.initialize();
	}

	@Override
	public void onTerraBlenderInitialized() {
		AutoConfig.register(VothretConfig.class, GsonConfigSerializer::new);
		config = AutoConfig.getConfigHolder(VothretConfig.class).getConfig();

		Regions.register(new VothretRegion(Identifier.fromNamespaceAndPath(MOD_ID, "overworld"), config.weight));
	}
}
