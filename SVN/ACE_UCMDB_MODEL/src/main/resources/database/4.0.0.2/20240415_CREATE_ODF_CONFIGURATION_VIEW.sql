CREATE OR REPLACE VIEW ODF_CONFIGURATION_VW AS SELECT DISTINCT

odf.*,
odt.name AS odf_type_name,
s.objectid AS site_objectid,
s.name AS site_name,
nep.name AS net_status_name,
oc.name AS odfcabinet_name,
oc.columnSize,
om.name AS odfmagazine_name,
op.rowIndex,
op.columnIndex,
(oc.columnSize * (op.rowIndex - 1) + op.columnIndex) AS Magazine_Port_Number

FROM odf

LEFT JOIN site s ON odf.siteid = s.siteid
LEFT JOIN nepstatus nep ON odf.net_status = nep.id
LEFT JOIN odftype odt ON odf.odftypeid = odt.odftypeid
LEFT JOIN odfcabinet oc ON odf.odfid = oc.odfid
LEFT JOIN odfmagazine om ON oc.cabinetid = om.cabinetid
LEFT JOIN odfport op ON om.magazineid = op.magazineid;
