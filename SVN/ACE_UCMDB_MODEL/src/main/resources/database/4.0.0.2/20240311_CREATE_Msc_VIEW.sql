CREATE OR REPLACE VIEW MSC_VW AS SELECT
    msc.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name
    
FROM
    msc
    LEFT JOIN site         s ON s.siteid = msc.siteid
    LEFT JOIN msctype      type ON msc.msctypeid = type.msctypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = msc.net_status;