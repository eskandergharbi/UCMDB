CREATE OR REPLACE VIEW SGW_VW AS SELECT
    sgw.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    sgw
    LEFT JOIN site         s ON s.siteid = sgw.siteid
    LEFT JOIN sgwtype      type ON sgw.sgwtypeid = type.sgwtypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = sgw.net_status;