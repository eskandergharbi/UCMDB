CREATE OR REPLACE VIEW IPCLK_VW AS SELECT
    ipclk.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
     
FROM
    ipclk
    LEFT JOIN site         s ON s.siteid = ipclk.siteid
    LEFT JOIN ipclktype      type ON ipclk.ipclktypeid = type.ipclktypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = ipclk.net_status;