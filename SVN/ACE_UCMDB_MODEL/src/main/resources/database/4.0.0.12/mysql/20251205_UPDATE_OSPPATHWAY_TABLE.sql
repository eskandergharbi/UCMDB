-- 1) Ensure table uses InnoDB (needed for spatial index)
ALTER TABLE OSPPATHWAY
  ENGINE = InnoDB;

-- 2) Add the new spatial geometry column (LineString in WGS84 / 4326)
ALTER TABLE OSPPATHWAY
  ADD COLUMN GEOM_NATIVE LINESTRING SRID 4326 NULL;


-- 4) Create spatial index on the new geometry column
ALTER TABLE OSPPATHWAY
  ADD SPATIAL INDEX OSPPATHWAY_GEOM_SIDX (GEOM_NATIVE);

-- 5) Drop the old raw + envelope columns
ALTER TABLE OSPPATHWAY
  DROP COLUMN GEOMETRY_RAW,
  DROP COLUMN MIN_X,
  DROP COLUMN MIN_Y,
  DROP COLUMN MAX_X,
  DROP COLUMN MAX_Y;
