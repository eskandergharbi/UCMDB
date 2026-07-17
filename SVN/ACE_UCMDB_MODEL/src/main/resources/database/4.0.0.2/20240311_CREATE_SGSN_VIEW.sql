CREATE OR REPLACE VIEW SGSN_VW AS SELECT
    sgsn.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name,
    mfp.objectid AS mfspiece_objectid
     
FROM
    sgsn
    LEFT JOIN site s ON s.siteid = sgsn.siteid
    LEFT JOIN sgsntype type ON sgsn.sgsntypeid = type.sgsntypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN nepStatus nep ON nep.id = sgsn.net_status
    LEFT JOIN mfspiece mfp ON mfp.sgsnid = sgsn.sgsnid;