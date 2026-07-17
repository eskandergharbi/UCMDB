CREATE OR REPLACE VIEW CC_INFORMATION_VW AS 
SELECT
    ccinformation.*,
    ne_view.SITE_NAME,
    ne_view.SITEID,
    ne_view.OBJECTID,
    ne_view.NODE_TYPE,
    s.latitude,
    s.longitude,
    s.CHANGEDBY,
	s.INSERTEDBY,
	s.CHANGEDATE,
	s.INSERTDATE,
    nep.name AS net_status_name
    
FROM ccinformation
LEFT JOIN ne_view ON ne_view.NODE_ID = ccinformation.NODEID
LEFT JOIN site s ON s.siteid = ne_view.SITEID
LEFT JOIN NepStatus    nep ON nep.id = s.net_status;

