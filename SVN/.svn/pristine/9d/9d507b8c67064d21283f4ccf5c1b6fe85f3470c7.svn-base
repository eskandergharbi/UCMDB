CREATE OR REPLACE VIEW HSS_VW AS SELECT
    hss.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
     
FROM
    hss
    LEFT JOIN site         s ON s.siteid = hss.siteid
    LEFT JOIN hsstype      type ON hss.hsstypeid = type.hsstypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = hss.net_status;