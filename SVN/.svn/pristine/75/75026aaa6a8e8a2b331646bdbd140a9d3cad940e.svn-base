CREATE OR REPLACE VIEW HUB_SITE_VW AS 
SELECT DISTINCT
   s.*,
   nep.name AS net_status_name,
   swa.warehouse_name,
   z.name AS zone_name,
   a.name AS area_name,
   ec.category_name,
   dc.demarcationtypename,
   sp.priorityname
   
FROM site s
LEFT JOIN nepstatus nep ON nep.id = s.net_status
LEFT JOIN site_warehouse_association swa ON swa.site_object_id=s.objectid
LEFT JOIN zone z ON z.zone_id=s.zone_id
LEFT JOIN area a ON a.area_id=z.area_id
LEFT JOIN element_category ec ON ec.category_id=s.categoryid
LEFT JOIN demarcationtype dc ON dc.demarcationtypeid=s.demarcationtype
LEFT JOIN sitepriority sp ON sp.priorityid=s.priority;
