package com.voidtier.arsenal;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class VTAPlugin extends JavaPlugin {

    private static VTAPlugin instance;

    public static VTAPlugin get() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;

        PluginCommand cmd = getCommand("vta");
        if (cmd != null) {
            GiveCommand giveCommand = new GiveCommand();
            cmd.setExecutor(giveCommand);
            cmd.setTabCompleter(giveCommand);
        }

        getServer().getPluginManager().registerEvents(new ChargeAbilityListener(this), this);

        getLogger().info("VoidTier Arsenal loaded: " + WeaponType.values().length + " weapons registered.");
    }

    @Override
    public void onDisable() {
        ChargeAbilityListener.cancelAll();
    }
}
