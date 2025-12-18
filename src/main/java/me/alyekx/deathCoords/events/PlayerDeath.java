package me.alyekx.deathCoords.events;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class PlayerDeath implements Listener {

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
                .text(String.format("[%d, %d, %d]", x, y, z))
                .color(NamedTextColor.GREEN)
                .clickEvent(ClickEvent.copyToClipboard(String.format("%d %d %d", x, y, z)))
                .hoverEvent(HoverEvent.showText(Component.text("Click to copy")));

        Bukkit.broadcast(deathMessage);

        player.sendMessage(Component.text("Death location: ").append(coords));
    }
}
