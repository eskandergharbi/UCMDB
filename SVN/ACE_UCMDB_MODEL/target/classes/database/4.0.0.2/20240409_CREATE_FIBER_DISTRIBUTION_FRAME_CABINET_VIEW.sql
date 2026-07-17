CREATE OR REPLACE VIEW FIBER_DISTRIBUTION_FRAME_CABINET_VW AS SELECT

odfc.*,
odf.objectid AS odf_objectid,
odf.versionid

FROM odfcabinet odfc
INNER JOIN odf ON odfc.odfid = odf.odfid;
