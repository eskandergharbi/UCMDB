-- ===========================
-- ZONE
-- ===========================
ALTER TABLE ZONE ADD (GEOMETRY_RAW BLOB);

ALTER TABLE ZONE
  ADD (
    MIN_X BINARY_DOUBLE,
    MIN_Y BINARY_DOUBLE,
    MAX_X BINARY_DOUBLE,
    MAX_Y BINARY_DOUBLE
  );
  
-- ===========================
-- OSPPATHWAY
-- ===========================
  
ALTER TABLE OSPPATHWAY ADD (GEOMETRY_RAW BLOB);

ALTER TABLE OSPPATHWAY
  ADD (
    MIN_X BINARY_DOUBLE,
    MIN_Y BINARY_DOUBLE,
    MAX_X BINARY_DOUBLE,
    MAX_Y BINARY_DOUBLE
  );
