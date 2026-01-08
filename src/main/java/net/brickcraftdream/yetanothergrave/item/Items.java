package net.brickcraftdream.yetanothergrave.item;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class Items {

    public static ItemStack getRecoveryCompass(Location deathLocation) {
        ItemStack item = ItemStack.of(Material.COMPASS);
        ItemMeta meta = item.getItemMeta();
        List<Component> lore = item.lore();
        if(lore == null) lore = List.of(Component.text("Death Location: ").style(Style.style(TextColor.color(0xFFDA03)))
                .append(Component.text("X=").style(Style.style(TextColor.color(0xFFDA03)))));
        else lore.add(Component.text("Death Location: ").style(Style.style(TextColor.color(0xFFDA03)))
                .append(Component.text("X=").style(Style.style(TextColor.color(0xFFDA03))))
        );
        item.lore(lore);

        meta.displayName(Component.text("Recovery Compass"));
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        meta.addEnchant(Enchantment.INFINITY, 1, true);
        item.setItemMeta(meta);
        return item;
    }

    public static ItemStack getFilledGraveSlotItem() {
        ItemStack item = ItemStack.of(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta meta = item.getItemMeta();
        meta.customName(Component.text(""));
        meta.itemName(Component.text(""));
        meta.displayName(Component.text(""));
        item.setItemMeta(meta);
        return item;
    }
}
