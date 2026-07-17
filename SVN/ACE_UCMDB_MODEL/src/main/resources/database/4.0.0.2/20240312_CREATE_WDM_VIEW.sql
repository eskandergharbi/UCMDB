CREATE OR REPLACE VIEW Wdm_VW AS SELECT
    Wdm.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid As site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    Wdm
    LEFT JOIN site         s ON s.siteid = Wdm.siteid
    LEFT JOIN WdmType      type ON Wdm.WdmTYPEID = type.WdmTYPEID
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = Wdm.net_status;