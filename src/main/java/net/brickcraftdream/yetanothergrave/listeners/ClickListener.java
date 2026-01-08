package net.brickcraftdream.yetanothergrave.listeners;

import net.brickcraftdream.yetanothergrave.YetAnotherGrave;
import net.brickcraftdream.yetanothergrave.config.GraveRecord;
import net.brickcraftdream.yetanothergrave.graves.GraveService;
import net.brickcraftdream.yetanothergrave.gui.GraveGUI;
import net.brickcraftdream.yetanothergrave.item.Items;
import net.brickcraftdream.yetanothergrave.util.ItemStackBase64;
import org.bukkit.Input;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.player.PlayerInputEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class ClickListener implements Listener {

    private final YetAnotherGrave plugin;

    public ClickListener(YetAnotherGrave plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onRightClickInWorld(PlayerInteractEvent event) {
        Action action = event.getAction();
        Player player = event.getPlayer();
        Location clickLocation = event.getClickedBlock() == null ? null : event.getClickedBlock().getLocation();
        if (!action.isRightClick() || clickLocation == null || player.isSneaking()) return;
        GraveGUI graveGUI = new GraveGUI(player, clickLocation, plugin);
        player.openInventory(graveGUI.getInventory());
        event.setCancelled(true);
    }

    @EventHandler
    public void onShiftRightClickInWorld(PlayerInteractEvent event) {
        Action action = event.getAction();
        Player player = event.getPlayer();
        Location clickLocation = event.getClickedBlock() == null ? null : event.getClickedBlock().getLocation();
        if (!action.isRightClick() || !player.isSneaking() || clickLocation == null) return;
        Inventory inventory = player.getInventory();
        givePlayerItemsBack(inventory, player, clickLocation);
        event.setCancelled(true);
    }

    @EventHandler
    public void onClickInInventory(InventoryClickEvent event) {
        Inventory inventory = event.getInventory();
        int clickedSlot = event.getSlot();
        ItemStack clickedItem = event.getCurrentItem();
        Player player = event.getWhoClicked() instanceof Player ? (Player) event.getWhoClicked() : null;
        if(!(inventory.getHolder() instanceof GraveGUI graveGUI) || player == null || clickedItem == null) return;

        if(clickedItem.isSimilar(Items.getFilledGraveSlotItem())) event.setCancelled(true);
    }

    @EventHandler
    public void onItemMove(InventoryMoveItemEvent event) {

    }

    private void givePlayerItemsBack(Inventory inventory, Player player, Location clickLocation) {
        try {
            GraveService graveService = plugin.getGraveService();
            if(graveService.getGraveAtLocation(player.getUniqueId(), clickLocation).isEmpty()) throw new NoSuchFieldException("No grave found at this location");

            GraveRecord grave = graveService.getGraveAtLocation(player.getUniqueId(), clickLocation).get();
            List<ItemStack> items = Arrays.stream(ItemStackBase64.deserializeItemArray(grave.getContentsBase64())).toList();

            String[] graveContentsRaw = grave.getContentsBase64();

            for(int slot = 0; slot < inventory.getSize(); slot++) {
                if(items.get(slot) == null || inventory.getItem(slot) != null) continue;
                inventory.setItem(slot, items.get(slot));
                graveContentsRaw[slot] = null;
            }
            grave.setContentsBase64(graveContentsRaw);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
