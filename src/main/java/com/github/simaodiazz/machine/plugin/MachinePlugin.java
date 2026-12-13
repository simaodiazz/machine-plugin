package com.github.simaodiazz.machine.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class MachinePlugin extends JavaPlugin {

    private static MachinePlugin instance;

    @Override
    public void onLoad() {
        instance = this;
    }

    @Override
    public void onEnable() {

    }

    @Override
    public void onDisable() {

    }
}
