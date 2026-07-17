CREATE OR REPLACE VIEW COPPER_DISTRIBUTION_FRAME_CABINET_VW AS SELECT

mdfc.*,
mdf.objectid AS mdf_objectid,
mdf.versionid


FROM mdfcabinet mdfc
LEFT JOIN mdf ON mdf.mdfid = mdfc.mdfid;
