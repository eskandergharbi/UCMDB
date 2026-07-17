CREATE OR REPLACE VIEW VSAT_SERVICE_VW AS
SELECT
    idu.*,
    sc.NODETYPE,
    sc.NODETYPEMODEL,
    sc.SITENAME,
    sc.ZONE AS zone,
    s.LATITUDE,
    s.LONGITUDE,
    s.ADDRESS,
    s.TERRAINUSED,
    s.objectid AS site_objectid,
    sc.PARENTHUBSITENAME,
    sc.MANUFACTURER,
    sc.SITEPRIORITY,
    sc.ONAIRDATE,
    sc.NODEID,
    sc.NODENAME,
    satCat.NAME AS satellite_category_name,
    type.name  AS type_name,
    satCat.DESCRIPTION AS satellite_category_description,
    nep.name AS net_status_name
    
FROM
    Idu idu
    LEFT JOIN SiteComponent sc ON sc.SITEID = idu.SITEID
    LEFT JOIN Site s ON s.SITEID = sc.SITEID
	LEFT JOIN idutype      type ON idu.idutypeid = type.idutypeid
    LEFT JOIN SATELLITE_CATEGORY satCat ON satCat.ID = idu.SATELLITE_CATEGORY_ID
    LEFT JOIN NepStatus    nep ON nep.id = idu.net_status;
