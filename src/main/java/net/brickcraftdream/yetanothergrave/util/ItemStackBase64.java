package net.brickcraftdream.yetanothergrave.util;

import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

public final class ItemStackBase64 {

    private ItemStackBase64() {
    }

    public static String[] serializeItemArray(ItemStack[] items) {
        if (items == null) return new String[0];
        String[] out = new String[items.length];
        for (int i = 0; i < items.length; i++) {
            out[i] = serialize(items[i]);
        }
        return out;
    }

    public static ItemStack[] deserializeItemArray(String[] base64) {
        if (base64 == null) return new ItemStack[0];
        ItemStack[] out = new ItemStack[base64.length];
        for (int i = 0; i < base64.length; i++) {
            out[i] = deserialize(base64[i]);
        }
        return out;
    }

    public static String serialize(ItemStack item) {
        if (item == null) return null;
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            try (BukkitObjectOutputStream oos = new BukkitObjectOutputStream(baos)) {
                oos.writeObject(item);
            }
            return Base64.getEncoder().encodeToString(baos.toByteArray());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to serialize item", e);
        }
    }

    public static ItemStack deserialize(String encoded) {
        if (encoded == null || encoded.isBlank()) return null;
        byte[] data = Base64.getDecoder().decode(encoded);
        try (BukkitObjectInputStream ois = new BukkitObjectInputStream(new ByteArrayInputStream(data))) {
            Object obj = ois.readObject();
            return (ItemStack) obj;
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Failed to deserialize item", e);
        }
    }
}

