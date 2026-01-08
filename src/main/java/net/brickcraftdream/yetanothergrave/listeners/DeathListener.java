package net.brickcraftdream.yetanothergrave.listeners;

import net.brickcraftdream.yetanothergrave.YetAnotherGrave;
import net.brickcraftdream.yetanothergrave.item.RecoveryCompass;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.inventory.ItemStack;

import java.io.IOException;

public class DeathListener implements Listener {

    private final YetAnotherGrave plugin;

    public DeathListener(YetAnotherGrave plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (!plugin.getConfigHandler().getPluginConfig().isStoreOnDeath()) return;
        try {
            Player player = event.getPlayer();
            plugin.getGraveService().createGraveFromPlayer(player);
            World world = player.getWorld();
            world.setType(player.getWorld().getBlockAt(player.getLocation()).getLocation(), Material.LODESTONE);
            plugin.recentlyDiedPlayers.add(player);
            event.getDrops().clear();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save grave", e);
        }
    }

    @EventHandler
    public void onPlayerRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();
        if(plugin.recentlyDiedPlayers.contains(player)) {
            player.give(new RecoveryCompass(ItemStack.of(Material.COMPASS), player.getLastDeathLocation()));
            plugin.recentlyDiedPlayers.remove(player);
        }
    }
}
