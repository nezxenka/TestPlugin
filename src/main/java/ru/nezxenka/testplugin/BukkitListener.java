package ru.nezxenka.testplugin;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.nezxenka.testplugin.event.PlayerPlaceOreEvent;

public class BukkitListener implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    private void on(PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        player.sendMessage("Добро пожаловать на сервер, "+ ChatColor.AQUA +player.getName());
    }

    @EventHandler
    private void on(BlockPlaceEvent event) {
        final Block block = event.getBlock();
        if (block.getType() == Material.IRON_ORE
                || block.getType() == Material.GOLD_ORE
                || block.getType() == Material.COAL_ORE
                || block.getType() == Material.DIAMOND_ORE
                || block.getType() == Material.EMERALD_ORE
                || block.getType() == Material.REDSTONE_ORE
                || block.getType() == Material.LAPIS_ORE
                || block.getType() == Material.NETHER_QUARTZ_ORE
                || block.getType() == Material.NETHER_GOLD_ORE
                || block.getType() == Material.ANCIENT_DEBRIS) {
            final PlayerPlaceOreEvent e = new PlayerPlaceOreEvent(event.getPlayer(), block);
            Bukkit.getPluginManager().callEvent(e);
        }
    }

    @EventHandler
    private void on(PlayerPlaceOreEvent event) {
        event.getPlayer().sendMessage("Ты поставил руду!!!");
    }
}
