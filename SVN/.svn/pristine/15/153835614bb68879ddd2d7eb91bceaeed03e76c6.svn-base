CREATE OR REPLACE VIEW PGW_VW AS SELECT
    pgw.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    pgw
    LEFT JOIN site         s ON s.siteid = pgw.siteid
    LEFT JOIN pgwtype      type ON pgw.pgwtypeid = type.pgwtypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = pgw.net_status;