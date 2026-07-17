CREATE OR REPLACE VIEW ISLAND_SITE_VW AS 
SELECT DISTINCT
   site.*,
   nep.name AS status_name,
   zone.name AS zone_name,
   (SELECT COUNT(*) FROM site) AS site_count
  
   
FROM site

LEFT JOIN nepstatus nep ON site.net_status = nep.id
LEFT JOIN zone ON site.zone_id=zone.zone_id;
