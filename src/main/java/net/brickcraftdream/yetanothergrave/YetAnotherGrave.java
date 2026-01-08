package net.brickcraftdream.yetanothergrave;

import net.brickcraftdream.yetanothergrave.config.ConfigHandler;
import net.brickcraftdream.yetanothergrave.graves.GraveService;
import net.brickcraftdream.yetanothergrave.listeners.ClickListener;
import net.brickcraftdream.yetanothergrave.listeners.DeathListener;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class YetAnotherGrave extends JavaPlugin {

    private ConfigHandler configHandler;
    private GraveService graveService;

    public List<Player> recentlyDiedPlayers = new ArrayList<>();

    @Override
    public void onEnable() {
        this.configHandler = new ConfigHandler(getDataFolder().toPath());
        try {
            this.configHandler.load();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config", e);
        }

        this.graveService = new GraveService(configHandler);

        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
        getServer().getPluginManager().registerEvents(new ClickListener(this), this);
    }

    @Override
    public void onDisable() {
    }

    public ConfigHandler getConfigHandler() {
        return configHandler;
    }

    public GraveService getGraveService() {
        return graveService;
    }
}
