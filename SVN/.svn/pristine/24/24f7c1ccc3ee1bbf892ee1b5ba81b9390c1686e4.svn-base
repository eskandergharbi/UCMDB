CREATE OR REPLACE VIEW GGSN_VW AS SELECT
    ggsn.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    ggsn
    LEFT JOIN site         s ON s.siteid = ggsn.siteid
    LEFT JOIN ggsntype      type ON ggsn.ggsntypeid = type.ggsntypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = ggsn.net_status;