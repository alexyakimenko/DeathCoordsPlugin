package me.alyekx.deathCoords.events;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.configuration.Configuration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Objects;

public class PlayerDeath implements Listener {
    private final Configuration config;

    public PlayerDeath(Configuration config) {
        this.config = config;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        var deathMessage = event.deathMessage();
        if(deathMessage == null) return;

        // I will manually broadcast death message
        event.deathMessage(null);

        Player player = event.getPlayer();

        int x = player.getLocation().getBlockX();
        int y = player.getLocation().getBlockY();
        int z = player.getLocation().getBlockZ();

        TextComponent coords = Component // [x, y, z] with hover effect & click to copy
                .text(String.format(Objects.requireNonNull(config.getString("death_coords.format.message")), x, y, z))
                .color(NamedTextColor.GREEN)
                .clickEvent(ClickEvent.copyToClipboard(String.format(Objects.requireNonNull(config.getString("death_coords.format.clipboard")), x, y, z)))
                .hoverEvent(HoverEvent.showText(Component.text(Objects.requireNonNull(config.getString("messages.hover")))));

        Bukkit.broadcast(deathMessage);

        player.sendMessage(Component.text(Objects.requireNonNull(config.getString("messages.location"))).append(coords));
    }
}
