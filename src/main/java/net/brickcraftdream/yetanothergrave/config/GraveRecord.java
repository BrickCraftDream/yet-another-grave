package net.brickcraftdream.yetanothergrave.config;

import java.util.UUID;

public class GraveRecord {
    private UUID graveId;
    private long createdAtEpochMillis;
    private long lastUpdatedEpochMillis;
    private GraveLocation location;
    private String[] contentsBase64;
    private boolean looted;

    public UUID getGraveId() {
        return graveId;
    }

    public void setGraveId(UUID graveId) {
        this.graveId = graveId;
    }

    public long getCreatedAtEpochMillis() {
        return createdAtEpochMillis;
    }

    public void setCreatedAtEpochMillis(long createdAtEpochMillis) {
        this.createdAtEpochMillis = createdAtEpochMillis;
    }

    public long getLastUpdatedEpochMillis() {
        return lastUpdatedEpochMillis;
    }

    public void setLastUpdatedEpochMillis(long lastUpdatedEpochMillis) {
        this.lastUpdatedEpochMillis = lastUpdatedEpochMillis;
    }

    public GraveLocation getLocation() {
        return location;
    }

    public void setLocation(GraveLocation location) {
        this.location = location;
    }

    public String[] getContentsBase64() {
        return contentsBase64;
    }

    public void setContentsBase64(String[] contentsBase64) {
        this.contentsBase64 = contentsBase64;
    }

    public boolean isLooted() {
        return looted;
    }

    public void setLooted(boolean looted) {
        this.looted = looted;
    }
}

