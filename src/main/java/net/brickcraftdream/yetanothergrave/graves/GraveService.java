package net.brickcraftdream.yetanothergrave.graves;

import net.brickcraftdream.yetanothergrave.config.ConfigHandler;
import net.brickcraftdream.yetanothergrave.config.GraveLocation;
import net.brickcraftdream.yetanothergrave.config.GraveRecord;
import net.brickcraftdream.yetanothergrave.config.PlayerGravesConfig;
import net.brickcraftdream.yetanothergrave.util.ItemStackBase64;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class GraveService {

    private final ConfigHandler configHandler;

    public GraveService(ConfigHandler configHandler) {
        this.configHandler = configHandler;
    }

    public GraveRecord createGraveFromPlayer(Player player) throws IOException {
        UUID playerId = player.getUniqueId();
        PlayerGravesConfig cfg = configHandler.getPlayerGraves(playerId);

        long now = System.currentTimeMillis();

        GraveRecord record = new GraveRecord();
        record.setGraveId(UUID.randomUUID());
        record.setCreatedAtEpochMillis(now);
        record.setLastUpdatedEpochMillis(now);
        record.setLocation(toGraveLocation(player.getWorld().getBlockAt(player.getLocation()).getLocation()));

        ItemStack[] contents = player.getInventory().getContents();
        record.setContentsBase64(ItemStackBase64.serializeItemArray(contents));
        record.setLooted(false);

        cfg.getGraves().add(record);
        configHandler.savePlayerGraves(playerId, cfg);
        return record;
    }

    public Optional<GraveRecord> getLatestUnlootedGrave(UUID playerId) throws IOException {
        PlayerGravesConfig cfg = configHandler.getPlayerGraves(playerId);
        return cfg.getGraves().stream()
                .filter(g -> !g.isLooted())
                .max(Comparator.comparingLong(GraveRecord::getCreatedAtEpochMillis));
    }

    public void markLooted(UUID playerId, UUID graveId) throws IOException {
        PlayerGravesConfig cfg = configHandler.getPlayerGraves(playerId);
        for (GraveRecord g : cfg.getGraves()) {
            if (graveId.equals(g.getGraveId())) {
                g.setLooted(true);
                g.setLastUpdatedEpochMillis(System.currentTimeMillis());
                break;
            }
        }
        configHandler.savePlayerGraves(playerId, cfg);
    }

    public ItemStack[] getContents(GraveRecord record) {
        return ItemStackBase64.deserializeItemArray(record.getContentsBase64());
    }

    public List<GraveRecord> getAllGraves(UUID playerId) throws IOException {
        PlayerGravesConfig cfg = configHandler.getPlayerGraves(playerId);
        return new ArrayList<>(cfg.getGraves());
    }

    public Optional<GraveRecord> getGraveAtLocation(UUID playerId, Location location) throws IOException {
        PlayerGravesConfig cfg = configHandler.getPlayerGraves(playerId);
        String worldName = location.getWorld() != null ? location.getWorld().getName() : null;
        UUID worldId = location.getWorld() != null ? location.getWorld().getUID() : null;

        for (GraveRecord g : cfg.getGraves()) {
            GraveLocation gl = g.getLocation();
            if (gl == null) continue;
            if (!worldMatches(gl, worldId, worldName)) continue;
            if (gl.getX() == location.getX() && gl.getY() == location.getY() && gl.getZ() == location.getZ()) {
                return Optional.of(g);
            }
        }

        return Optional.empty();
    }

    private static boolean worldMatches(GraveLocation gl, UUID worldId, String worldName) {
        if (worldId != null && gl.getWorldId() != null) {
            return worldId.equals(gl.getWorldId());
        }
        if (worldName != null && gl.getWorldName() != null) {
            return worldName.equals(gl.getWorldName());
        }
        return worldId == null && worldName == null && gl.getWorldId() == null && gl.getWorldName() == null;
    }

    private static GraveLocation toGraveLocation(Location loc) {
        GraveLocation gl = new GraveLocation();
        if (loc.getWorld() != null) {
            gl.setWorldId(loc.getWorld().getUID());
            gl.setWorldName(loc.getWorld().getName());
        }
        gl.setX(loc.getX());
        gl.setY(loc.getY());
        gl.setZ(loc.getZ());
        gl.setYaw(loc.getYaw());
        gl.setPitch(loc.getPitch());
        return gl;
    }
}
