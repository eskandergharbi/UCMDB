CREATE OR REPLACE VIEW Dxx_VW AS SELECT
    Dxx.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    Dxx
    LEFT JOIN site         s ON s.siteid = Dxx.siteid
    LEFT JOIN DxxType      type ON Dxx.DxxTYPEID = type.DxxTYPEID
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = dxx.net_status;