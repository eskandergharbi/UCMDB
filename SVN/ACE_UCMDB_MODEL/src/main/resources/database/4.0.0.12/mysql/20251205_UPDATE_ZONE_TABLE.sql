-- 1) Make sure ZONE uses InnoDB (required for spatial index)
ALTER TABLE ZONE
  ENGINE = InnoDB;

-- 2) Add the new spatial geometry column (WGS84 / SRID 4326)
ALTER TABLE ZONE
  ADD COLUMN GEOM_NATIVE POLYGON SRID 4326 NULL;


-- 4) Create spatial index on the new column
ALTER TABLE ZONE
  ADD SPATIAL INDEX ZONE_GEOM_SIDX (GEOM_NATIVE);

-- 5) Drop old raw + envelope columns (no longer needed)
ALTER TABLE ZONE
  DROP COLUMN GEOMETRY_RAW,
  DROP COLUMN MIN_X,
  DROP COLUMN MIN_Y,
  DROP COLUMN MAX_X,
  DROP COLUMN MAX_Y;


