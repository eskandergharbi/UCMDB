CREATE OR REPLACE VIEW HLR_VW AS SELECT
    hlr.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    hlr
    LEFT JOIN site         s ON s.siteid = hlr.siteid
    LEFT JOIN hlrtype      type ON hlr.hlrtypeid = type.hlrtypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = hlr.net_status;