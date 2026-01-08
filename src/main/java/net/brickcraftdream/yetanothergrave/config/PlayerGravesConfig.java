package net.brickcraftdream.yetanothergrave.config;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlayerGravesConfig {
    private int schemaVersion = 1;
    private UUID playerId;
    private List<GraveRecord> graves = new ArrayList<>();

    public int getSchemaVersion() {
        return schemaVersion;
    }

    public void setSchemaVersion(int schemaVersion) {
        this.schemaVersion = schemaVersion;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public List<GraveRecord> getGraves() {
        return graves;
    }

    public void setGraves(List<GraveRecord> graves) {
        this.graves = graves;
    }
}

