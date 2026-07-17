CREATE OR REPLACE VIEW EXCHANGE_VW AS SELECT DISTINCT

f_ex.*,
s.objectid AS site_objectid,
s.name AS site_name,
z.zone_id,
nep.name AS net_status_name


FROM fn_exchange f_ex
LEFT JOIN site s ON s.siteid = f_ex.site_id
LEFT JOIN zone z ON z.zone_id = s.zone_id
LEFT JOIN nepstatus nep ON nep.id = f_ex.net_status;
