CREATE OR REPLACE VIEW IT_MISC_TRAFFIC_VW AS 
SELECT
    MiscTraffic.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    nep.name AS net_status_name
    
FROM MiscTraffic
 LEFT JOIN site         s ON s.siteid = MiscTraffic.siteid
 LEFT JOIN NepStatus    nep ON nep.id = MiscTraffic.net_status;