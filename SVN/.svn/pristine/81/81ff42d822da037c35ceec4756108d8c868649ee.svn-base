CREATE OR REPLACE VIEW COPPER_DISTRIBUTION_FRAME_MAGAZINE_VW AS SELECT

mdfm.*,
mdfc.name AS mdf_cabinet_name,
mdf.objectid AS mdf_objectid,
mdf.versionid


FROM mdfmagazine mdfm
LEFT JOIN mdfcabinet mdfc ON mdfc.cabinetid = mdfm.cabinetid
LEFT JOIN mdf ON mdf.mdfid = mdfc.mdfid;
