package net.brickcraftdream.yetanothergrave.item;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecoveryCompass extends ItemStack {

    public RecoveryCompass(ItemStack item, Location deathLocation) {
        super(item);
        List<Component> lore = item.lore();
        if(lore == null) lore = List.of(Component.text("Death Location: ").style(Style.style(TextColor.color(0xFFDA03)))
                .append(Component.text("X=").style(Style.style(TextColor.color(0xFFDA03)))));
        else lore.add(Component.text("Death Location: ").style(Style.style(TextColor.color(0xFFDA03)))
                        .append(Component.text("X=").style(Style.style(TextColor.color(0xFFDA03))))
                );
        item.lore(lore);
    }


}
