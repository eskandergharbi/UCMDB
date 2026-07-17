CREATE OR REPLACE VIEW MATRIX_RESOURCE_USAGE_VW AS 
SELECT
    adm.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    nep.name AS net_status_name,
    admtype.name AS adm_type
    
FROM adm

 LEFT JOIN site         s ON s.siteid = adm.siteid
 LEFT JOIN admtype      ON admtype.admtypeid = adm.admtypeid
 LEFT JOIN NepStatus    nep ON nep.id = adm.net_status;