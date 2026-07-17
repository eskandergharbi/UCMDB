CREATE OR REPLACE VIEW Ddf_VW AS SELECT
    GsmDfd.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    nep.name AS net_status_name
    
FROM
    GsmDfd
    LEFT JOIN site         s ON s.siteid = GsmDfd.siteid
    LEFT JOIN NepStatus    nep ON nep.id = GsmDfd.net_status;