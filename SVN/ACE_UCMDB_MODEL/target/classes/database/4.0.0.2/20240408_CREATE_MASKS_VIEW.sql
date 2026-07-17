CREATE OR REPLACE VIEW MASKS_VW AS SELECT

mask.*,
s.objectid AS site_objectid,
mtype.name  AS mask_type,
nep.name AS net_status_name

FROM mask

LEFT JOIN site         s ON s.siteid = mask.siteid
LEFT JOIN masktype mtype ON mtype.masktypeid = mask.masktypeid
LEFT JOIN nepstatus    nep ON nep.id = mask.net_status;