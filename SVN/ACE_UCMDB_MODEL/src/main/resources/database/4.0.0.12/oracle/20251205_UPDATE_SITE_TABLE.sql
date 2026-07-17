------------------------------------------------------------
-- 1) Add native geometry column
------------------------------------------------------------
ALTER TABLE SITE
  ADD (
    GEOM_NATIVE MDSYS.SDO_GEOMETRY
  );

------------------------------------------------------------
-- 2) Register geometry in USER_SDO_GEOM_METADATA
--    Adjust SRID if you are not using 4326
------------------------------------------------------------
INSERT INTO USER_SDO_GEOM_METADATA (
    TABLE_NAME,
    COLUMN_NAME,
    DIMINFO,
    SRID
) VALUES (
    'SITE',
    'GEOM_NATIVE',
    MDSYS.SDO_DIM_ARRAY(
      MDSYS.SDO_DIM_ELEMENT('X', -180, 180, 0.005),
      MDSYS.SDO_DIM_ELEMENT('Y', -90,  90,  0.005)
    ),
    4326
);

------------------------------------------------------------
-- 3) Create spatial index on the new column
------------------------------------------------------------
CREATE INDEX SITE_GEOM_SIDX
  ON SITE (GEOM_NATIVE)
  INDEXTYPE IS MDSYS.SPATIAL_INDEX;
