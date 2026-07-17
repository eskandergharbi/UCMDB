CREATE OR REPLACE VIEW MSS_VW AS SELECT
    mss.*,
    s.name     AS site_name,
    s.latitude,
    s.objectid AS site_object_id,
    type.name  AS type_name,
    s.longitude,
    nep.name AS net_status_name
    
FROM
    mss
    LEFT JOIN msstype      type ON mss.msstypeid = type.msstypeid
    LEFT JOIN site s ON s.siteid = mss.siteid
    LEFT JOIN NepStatus    nep ON nep.id = mss.net_status;
    
