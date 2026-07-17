CREATE OR REPLACE VIEW TRAU_VW AS SELECT
    trau.*,
    s.name     AS site_name,
    s.latitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    s.longitude,
    nep.name AS net_status_name,
    
    manuf.name as manufacturer_name
    
FROM
    trau
    LEFT JOIN trautype      type ON trau.trautypeid = type.trautypeid
    LEFT JOIN site s ON s.siteid = trau.siteid
    LEFT JOIN NepStatus    nep ON nep.id = trau.net_status
    LEFT JOIN Manufacturer manuf ON type.manufacturerid = manuf.manufacturerid;
