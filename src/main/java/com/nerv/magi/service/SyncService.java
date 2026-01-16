package com.nerv.magi.service;

import com.nerv.magi.dto.SyncRecordRequest;
import com.nerv.magi.entity.SyncRecord;
import com.nerv.magi.repository.SyncRecordRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SyncService {

    private final SyncRecordRepository repo;

    public SyncService(SyncRecordRepository repo) {
        this.repo = repo;
    }

    public SyncRecord latest(String pilotId) {
        return repo.findTopByPilotIdOrderByTimestampDesc(pilotId).orElse(null);
    }

    public Page<SyncRecord> history(String pilotId, Pageable pageable) {
        return repo.findByPilotIdOrderByTimestampDesc(pilotId, pageable);
    }

    public SyncRecord record(SyncRecordRequest req, String recordedBy) {
        SyncRecord r = new SyncRecord();
        r.setPilotId(req.getPilotId());
        r.setSyncRate(req.getSyncRate());
        r.setNotes(req.getNotes());
        r.setRecordedBy(recordedBy);
        return repo.save(r);
    }
}
