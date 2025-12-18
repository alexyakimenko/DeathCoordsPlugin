package me.alyekx.deathCoords;

import me.alyekx.deathCoords.events.PlayerDeath;
import org.bukkit.plugin.java.JavaPlugin;

public final class DeathCoords extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        // Events
        this.getServer().getPluginManager().registerEvents(new PlayerDeath(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
