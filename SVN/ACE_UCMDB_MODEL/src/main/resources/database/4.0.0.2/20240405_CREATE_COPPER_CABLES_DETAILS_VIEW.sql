CREATE OR REPLACE VIEW COPPER_CABLES_DETAILS_VW AS SELECT

cp.*,
csu.name AS copper_sub_unit_name,
cc.name AS coppercable_name
FROM copper_pair cp
LEFT JOIN copper_sub_unit csu ON csu.id = cp.subunitid
LEFT JOIN coppercable cc ON cc.id = csu.copperid;