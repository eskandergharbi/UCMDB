CREATE OR REPLACE VIEW site_power_cooling_vw AS 
SELECT DISTINCT
   s.*,
   nep.name AS net_status_name
   
FROM site s
LEFT JOIN nepstatus nep ON nep.id = s.net_status;
