package net.brickcraftdream.yetanothergrave.config;

public class PluginConfig {
    private int schemaVersion = 1;
    private String perPlayerFolderName = "graves";
    private boolean storeOnDeath = true;

    public int getSchemaVersion() {
        return schemaVersion;
    }

    public void setSchemaVersion(int schemaVersion) {
        this.schemaVersion = schemaVersion;
    }

    public String getPerPlayerFolderName() {
        return perPlayerFolderName;
    }

    public void setPerPlayerFolderName(String perPlayerFolderName) {
        this.perPlayerFolderName = perPlayerFolderName;
    }

    public boolean isStoreOnDeath() {
        return storeOnDeath;
    }

    public void setStoreOnDeath(boolean storeOnDeath) {
        this.storeOnDeath = storeOnDeath;
    }
}
