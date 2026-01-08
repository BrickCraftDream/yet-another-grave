package net.brickcraftdream.yetanothergrave.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ConfigHandler {

    private final Path pluginFolder;
    private final Path pluginConfigPath;

    private final Gson gson;

    private net.brickcraftdream.yetanothergrave.config.PluginConfig pluginConfig;

    private Path perPlayerFolder;

    private final Map<UUID, PlayerGravesConfig> playerCache = new ConcurrentHashMap<>();

    public ConfigHandler(Path dataFolder) {
        this.pluginFolder = dataFolder;
        this.pluginConfigPath = this.pluginFolder.resolve("config.json");
        this.gson = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    }

    public void load() throws IOException {
        Files.createDirectories(pluginFolder);

        if (Files.exists(pluginConfigPath)) {
            this.pluginConfig = readJson(pluginConfigPath, net.brickcraftdream.yetanothergrave.config.PluginConfig.class);
        }

        if (this.pluginConfig == null) {
            this.pluginConfig = new net.brickcraftdream.yetanothergrave.config.PluginConfig();
            savePluginConfig();
        }

        String perPlayerName = this.pluginConfig.getPerPlayerFolderName();
        if (perPlayerName == null || perPlayerName.isBlank()) perPlayerName = "graves";
        this.perPlayerFolder = pluginFolder.resolve(perPlayerName);
        Files.createDirectories(perPlayerFolder);
    }

    public net.brickcraftdream.yetanothergrave.config.PluginConfig getPluginConfig() {
        return pluginConfig;
    }

    public void setPluginConfig(net.brickcraftdream.yetanothergrave.config.PluginConfig pluginConfig) {
        this.pluginConfig = pluginConfig;
    }

    public void savePluginConfig() throws IOException {
        if (pluginConfig == null) pluginConfig = new net.brickcraftdream.yetanothergrave.config.PluginConfig();
        writeJsonAtomic(pluginConfigPath, pluginConfig);
        String perPlayerName = pluginConfig.getPerPlayerFolderName();
        if (perPlayerName == null || perPlayerName.isBlank()) perPlayerName = "graves";
        this.perPlayerFolder = pluginFolder.resolve(perPlayerName);
        Files.createDirectories(perPlayerFolder);
    }

    public PlayerGravesConfig getPlayerGraves(UUID playerId) throws IOException {
        PlayerGravesConfig cached = playerCache.get(playerId);
        if (cached != null) return cached;

        PlayerGravesConfig loaded = loadPlayerGraves(playerId);
        playerCache.put(playerId, loaded);
        return loaded;
    }

    public PlayerGravesConfig loadPlayerGraves(UUID playerId) throws IOException {
        ensureLoaded();
        Path path = perPlayerFolder.resolve(playerId.toString() + ".json");

        PlayerGravesConfig cfg = null;
        if (Files.exists(path)) {
            cfg = readJson(path, PlayerGravesConfig.class);
        }
        if (cfg == null) {
            cfg = new PlayerGravesConfig();
            cfg.setPlayerId(playerId);
        }
        return cfg;
    }

    public void setPlayerGraves(UUID playerId, PlayerGravesConfig config) {
        playerCache.put(playerId, config);
    }

    public void savePlayerGraves(UUID playerId) throws IOException {
        PlayerGravesConfig cfg = playerCache.get(playerId);
        if (cfg == null) cfg = loadPlayerGraves(playerId);
        savePlayerGraves(playerId, cfg);
    }

    public void savePlayerGraves(UUID playerId, PlayerGravesConfig config) throws IOException {
        ensureLoaded();
        if (config.getPlayerId() == null) config.setPlayerId(playerId);
        Path path = perPlayerFolder.resolve(playerId.toString() + ".json");
        writeJsonAtomic(path, config);
        playerCache.put(playerId, config);
    }

    public void invalidate(UUID playerId) {
        playerCache.remove(playerId);
    }

    public void clearCache() {
        playerCache.clear();
    }

    public Path getPluginFolder() {
        return pluginFolder;
    }

    public Path getPerPlayerFolder() {
        return perPlayerFolder;
    }

    private void ensureLoaded() throws IOException {
        if (pluginConfig == null || perPlayerFolder == null) load();
    }

    private <T> T readJson(Path path, Class<T> type) throws IOException {
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            return gson.fromJson(reader, type);
        }
    }

    private void writeJsonAtomic(Path path, Object obj) throws IOException {
        Files.createDirectories(path.getParent());
        Path tmp = path.resolveSibling(path.getFileName().toString() + ".tmp");
        try (Writer writer = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
            gson.toJson(obj, writer);
        }
        Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }
}
