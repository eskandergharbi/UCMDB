CREATE OR REPLACE VIEW ADM_VW AS
SELECT
    adm.*,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    s.name AS site_name,
    t.name AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name,
    t.model AS type_model
FROM
    adm
    LEFT JOIN site s ON s.siteid = adm.siteid
    LEFT JOIN admType t ON adm.admTYPEID = t.admTYPEID
    LEFT JOIN manufacturer manuf ON t.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus nep ON nep.id = adm.net_status;