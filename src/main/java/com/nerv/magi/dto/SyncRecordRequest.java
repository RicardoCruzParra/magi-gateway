package com.nerv.magi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SyncRecordRequest {

    @NotBlank
    private String pilotId;

    @NotNull
    @Min(0) @Max(100)
    private Integer syncRate;

    private String notes;

    public String getPilotId() { return pilotId; }
    public void setPilotId(String pilotId) { this.pilotId = pilotId; }
    public Integer getSyncRate() { return syncRate; }
    public void setSyncRate(Integer syncRate) { this.syncRate = syncRate; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
