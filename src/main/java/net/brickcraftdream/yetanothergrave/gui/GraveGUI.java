package net.brickcraftdream.yetanothergrave.gui;

import net.brickcraftdream.yetanothergrave.YetAnotherGrave;
import net.brickcraftdream.yetanothergrave.config.GraveRecord;
import net.brickcraftdream.yetanothergrave.graves.GraveService;
import net.brickcraftdream.yetanothergrave.item.Items;
import net.brickcraftdream.yetanothergrave.util.ItemStackBase64;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

public class GraveGUI implements InventoryHolder {

    private final Player player;
    private final Inventory inventory;

    public GraveGUI(Player player, Location clickLocation, YetAnotherGrave plugin) {
        this.player = player;
        this.inventory = createGraveInventory(player, clickLocation, plugin);
    }

    private Inventory createGraveInventory(Player player, Location clickLocation, YetAnotherGrave plugin) {
        Inventory inventory = plugin.getServer().createInventory(this, 54, Component.text("Grave"));
        try {
            GraveService graveService = plugin.getGraveService();
            player.spawnParticle(Particle.END_ROD, clickLocation, 100, 0, 0, 0, 0);
            if(graveService.getGraveAtLocation(player.getUniqueId(), clickLocation).isEmpty()) throw new NoSuchFieldException("No grave found at this location");

            GraveRecord grave = graveService.getGraveAtLocation(player.getUniqueId(), clickLocation).get();
            List<ItemStack> items = Arrays.stream(ItemStackBase64.deserializeItemArray(grave.getContentsBase64())).toList();
            fillInventory(inventory, items);
        }
        catch (Exception ignored) {
            //throw new IllegalStateException("Failed to create grave inventory", e);
        }
        return inventory;
    }

    private void fillInventory(Inventory inventory, List<ItemStack> items) {
        for(int slot = 0; slot < inventory.getSize(); slot++) {
            inventory.setItem(slot, Items.getFilledGraveSlotItem());
        }
        //hotbar
        for(int hotbarSlot = 45; hotbarSlot < 54; hotbarSlot++) {
            if(items.get(hotbarSlot - 45) == null) continue;
            inventory.setItem(hotbarSlot, items.get(hotbarSlot - 45));
        }
        //normal inv slots
        for(int normalSlot = 18; normalSlot < 45; normalSlot++) {
            if(items.get(normalSlot - 10) == null) continue;
            inventory.setItem(normalSlot, items.get(normalSlot - 10));
        }
        //armor and shield
        if(items.get(39) != null) inventory.setItem(0, items.get(39));
        if(items.get(37) != null) inventory.setItem(1, items.get(37));
        if(items.get(38) != null) inventory.setItem(9, items.get(38));
        if(items.get(36) != null) inventory.setItem(10, items.get(36));
        if(items.get(40) != null) inventory.setItem(11, items.get(40));
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    public @NotNull Inventory getInventory() {
        return this.inventory;
    }
}
