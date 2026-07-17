CREATE OR REPLACE VIEW BSC_VW AS SELECT
    bsc.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    op.name    AS operator_name,
    nep.name AS net_status_name,
    sgsn.name AS sgsn_name,
    sgsn.objectid AS sgsn_objectid,
    msc.name AS msc_name,
    msc.objectid AS msc_objectid,
    manufacturer.name as MANUFACTUER_NAME
    
FROM
    bsc
    
    LEFT JOIN site s ON s.siteid = bsc.siteid
    LEFT JOIN bsctype      type ON bsc.bsctypeid = type.bsctypeid
    LEFT JOIN manufacturer   ON type.manufacturerid = manufacturer.manufacturerid
    LEFT JOIN operator op ON op.operatorid = bsc.operatorid
    LEFT JOIN NepStatus    nep ON nep.id = bsc.net_status
    LEFT JOIN Sgsn ON Sgsn.SGSNID = bsc.SGSNID
    LEFT JOIN MSC ON MSC.MSCID = bsc.MSCID; 