CREATE OR REPLACE VIEW FIBER_DISTRIBUTION_FRAME_MAGAZINE_VW AS SELECT
 
odfm.*,
odfc.name AS odf_cabinet_name,
odf.objectid AS odf_objectid,
odf.versionid,
odf.odfid as odfid
 
 
FROM odfmagazine odfm
INNER JOIN odfcabinet odfc ON odfc.cabinetid = odfm.cabinetid
INNER JOIN odf ON odf.odfid = odfc.odfid;