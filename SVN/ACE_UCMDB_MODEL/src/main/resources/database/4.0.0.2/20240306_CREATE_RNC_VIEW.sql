CREATE OR REPLACE VIEW RNC_VW AS SELECT
    rnc.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    op.name    AS operator_name,
    nep.name AS net_status_name,
    Msc.objectid AS msc_object_id,
    Sgsn.objectid AS sgsn_object_id
    
FROM
    rnc
    LEFT JOIN site s ON s.siteid = rnc.siteid
    LEFT JOIN rnctype      type ON rnc.rnctypeid = type.rnctypeid
    LEFT JOIN operator op ON op.operatorid = rnc.operatorid
    LEFT JOIN NepStatus    nep ON nep.id = rnc.net_status
    LEFT JOIN Msc   ON Msc.mscid = rnc.mscid
    LEFT JOIN Sgsn   ON Sgsn.sgsnid = rnc.sgsnid;
