package me.kangompk.vothret.config;

import me.kangompk.vothret.Vothret;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = Vothret.MOD_ID)
public class VothretConfig implements ConfigData {
    @ConfigEntry.Gui.PrefixText
    @ConfigEntry.Gui.RequiresRestart
    public int weight = 2;
}
