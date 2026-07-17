CREATE OR REPLACE VIEW MGW_VW AS SELECT
    mgw.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
     
FROM
    mgw
    LEFT JOIN site         s ON s.siteid = mgw.siteid
    LEFT JOIN mgwtype      type ON mgw.mgwtypeid = type.mgwtypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = mgw.net_status;