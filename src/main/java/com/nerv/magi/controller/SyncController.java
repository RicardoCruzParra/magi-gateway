package com.nerv.magi.controller;

import com.nerv.magi.dto.SyncRecordRequest;
import com.nerv.magi.dto.SyncQueryResponse;
import com.nerv.magi.entity.SyncRecord;
import com.nerv.magi.security.MagiPrincipal;
import com.nerv.magi.service.SyncService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/sync")
public class SyncController {

    private final SyncService syncService;

    public SyncController(SyncService syncService) {
        this.syncService = syncService;
    }

    private void enforceAccess(String requestedPilotId, MagiPrincipal p) {
        if ("COMMANDER".equals(p.clearance())) return;
        // OPERATOR: solo su propio pilotId
        if (p.pilotId() == null || !p.pilotId().equals(requestedPilotId)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN, "Access denied");
        }
    }

    @GetMapping("/{pilotId}")
    public SyncQueryResponse latest(@PathVariable String pilotId,
                                     @org.springframework.security.core.annotation.AuthenticationPrincipal MagiPrincipal p) {
        enforceAccess(pilotId, p);
        SyncRecord r = syncService.latest(pilotId);
        if (r == null) {
            return new SyncQueryResponse(pilotId, null, null, null);
        }
        return new SyncQueryResponse(r.getPilotId(), r.getSyncRate(), r.getNotes(), r.getTimestamp());
    }

    @GetMapping("/history/{pilotId}")
    public Page<SyncRecord> history(@PathVariable String pilotId,
                                    @RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size,
                                    @org.springframework.security.core.annotation.AuthenticationPrincipal MagiPrincipal p) {
        enforceAccess(pilotId, p);
        return syncService.history(pilotId, PageRequest.of(page, size));
    }

    @PostMapping("/record")
    public Map<String, Object> record(@Valid @RequestBody SyncRecordRequest req,
                                      @org.springframework.security.core.annotation.AuthenticationPrincipal MagiPrincipal p) {
        // Solo COMMANDER puede registrar
        if (!"COMMANDER".equals(p.clearance())) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN, "Commander only");
        }
        SyncRecord saved = syncService.record(req, p.email());
        return Map.of("id", saved.getId(), "pilotId", saved.getPilotId(), "timestamp", saved.getTimestamp());
    }
}
