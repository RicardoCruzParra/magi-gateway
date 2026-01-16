package com.nerv.magi.repository;

import com.nerv.magi.entity.SyncRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SyncRecordRepository extends JpaRepository<SyncRecord, Long> {
    Optional<SyncRecord> findTopByPilotIdOrderByTimestampDesc(String pilotId);
    Page<SyncRecord> findByPilotIdOrderByTimestampDesc(String pilotId, Pageable pageable);
}
