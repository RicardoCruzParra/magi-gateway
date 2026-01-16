package com.nerv.magi.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sync_records")
public class SyncRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pilot_id", nullable = false)
    private String pilotId;

    @Column(name = "sync_rate", nullable = false)
    private Integer syncRate;

    private String notes;

    @Column(name = "recorded_by", nullable = false)
    private String recordedBy; // email del operador

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @PrePersist
    void onCreate() {
        this.timestamp = LocalDateTime.now();
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPilotId() { return pilotId; }
    public void setPilotId(String pilotId) { this.pilotId = pilotId; }

    public Integer getSyncRate() { return syncRate; }
    public void setSyncRate(Integer syncRate) { this.syncRate = syncRate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getRecordedBy() { return recordedBy; }
    public void setRecordedBy(String recordedBy) { this.recordedBy = recordedBy; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
