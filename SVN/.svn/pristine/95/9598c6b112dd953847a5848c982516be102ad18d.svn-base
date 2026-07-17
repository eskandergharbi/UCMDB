
CREATE OR REPLACE VIEW UCMDB_ZONE_VW AS 
SELECT 
   zone.*,
   zt.name AS zone_type,
   nep.name AS status_name

FROM zone
LEFT JOIN zonetype zt ON zone.zonetypeid=zt.zonetypeid
LEFT JOIN nepstatus nep ON zone.net_status = nep.id;
