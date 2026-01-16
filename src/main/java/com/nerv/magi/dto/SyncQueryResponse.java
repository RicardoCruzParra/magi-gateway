package com.nerv.magi.dto;

import java.time.LocalDateTime;

public class SyncQueryResponse {
    private String pilotId;
    private Integer syncRate;
    private String notes;
    private LocalDateTime timestamp;

    public SyncQueryResponse(String pilotId, Integer syncRate, String notes, LocalDateTime timestamp) {
        this.pilotId = pilotId;
        this.syncRate = syncRate;
        this.notes = notes;
        this.timestamp = timestamp;
    }

    public String getPilotId() { return pilotId; }
    public Integer getSyncRate() { return syncRate; }
    public String getNotes() { return notes; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
