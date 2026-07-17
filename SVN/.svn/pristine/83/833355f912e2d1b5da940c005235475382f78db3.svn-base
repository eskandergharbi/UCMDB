CREATE OR REPLACE VIEW COAX_CABLE_DETAILS_VW AS SELECT DISTINCT

cc.*,
csu.name AS coax_sub_unit_name,
cp.name AS coax_pair_name,
nep.name AS net_status_name,
fr.name AS frontend

FROM coax_cable cc
LEFT JOIN coax_sub_unit csu ON csu.coax_id=cc.id
LEFT JOIN coax_pair cp ON cp.subunitid=csu.id
LEFT JOIN nepstatus nep ON nep.id = cp.net_status
LEFT JOIN fostrand fr ON fr.trlinkid = cp.trlinkid;