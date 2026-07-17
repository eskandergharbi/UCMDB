-- 1) Add native geometry column (POINT in SRID 4326)
ALTER TABLE SITE
  ADD COLUMN GEOM_NATIVE POINT SRID 4326 NULL;

-- 2) Create spatial index on the new geometry column
--    (Requires InnoDB with spatial support; 
ALTER TABLE SITE
  ADD SPATIAL INDEX SITE_GEOM_SIDX (GEOM_NATIVE);

