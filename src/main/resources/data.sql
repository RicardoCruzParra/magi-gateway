-- Passwords:
-- misato@nerv.un : katsuragi2015
-- ritsuko@nerv.un: akagi2015

INSERT INTO operators (email, password, clearance, pilot_id, created_at) VALUES
                                                                             ('misato@nerv.un',  '$2b$10$Vkm7rlEyFLpFy/.yhSaZSuTP98VsKq1SE/mEON330m7FXhyY2klii', 'COMMANDER', NULL, CURRENT_TIMESTAMP()),
                                                                             ('ritsuko@nerv.un', '$2b$10$omGIF3P0UdIzqvZMwOfUn.dPG5p0gdmGjBklTn.eAm55jDxDeDiUK', 'OPERATOR',  'PILOT-003', CURRENT_TIMESTAMP());

-- Some sync history
INSERT INTO sync_records (pilot_id, sync_rate, notes, recorded_by, timestamp) VALUES
                                                                                  ('PILOT-001', 84, 'Initial sync', 'misato@nerv.un', CURRENT_TIMESTAMP()),
                                                                                  ('PILOT-002', 92, 'Stable',       'misato@nerv.un', CURRENT_TIMESTAMP()),
                                                                                  ('PILOT-003', 67, 'Anomaly',      'ritsuko@nerv.un', CURRENT_TIMESTAMP());
