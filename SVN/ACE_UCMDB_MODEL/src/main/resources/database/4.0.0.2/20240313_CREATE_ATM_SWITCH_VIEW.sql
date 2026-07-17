CREATE OR REPLACE VIEW AtmSwitch_VW AS SELECT
    AtmSwitch.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    AtmSwitch
    LEFT JOIN site         s ON s.siteid = AtmSwitch.siteid
    LEFT JOIN AtmSwitchType      type ON AtmSwitch.AtmSwitchTYPEID = type.AtmSwitchTYPEID
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = AtmSwitch.net_status;