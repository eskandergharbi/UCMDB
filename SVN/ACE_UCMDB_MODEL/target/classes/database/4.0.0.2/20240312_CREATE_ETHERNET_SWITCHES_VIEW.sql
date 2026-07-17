CREATE OR REPLACE VIEW ETHERNET_SWITCHES_VW AS SELECT
    EthernetSwitch.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    EthernetSwitch
    LEFT JOIN site         s ON s.siteid = EthernetSwitch.siteid
    LEFT JOIN EthernetSwitchtype      type ON EthernetSwitch.EthernetSwitchTYPEID = type.EthernetSwitchTYPEID
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = EthernetSwitch.net_status;