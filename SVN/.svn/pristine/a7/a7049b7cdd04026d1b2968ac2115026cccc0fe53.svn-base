CREATE OR REPLACE VIEW XDSL_SPLITTER_VW AS
SELECT DISTINCT
    xs.*,
    s.objectid AS site_objectid,
    s.name as site_name,
    nep.name AS net_status_name,
    xst.name AS xdsl_splitter_type_name,
    s.latitude,
    s.longitude
    
FROM xdsl_splitter xs
    LEFT JOIN site s ON s.siteid = xs.siteid
    LEFT JOIN nepstatus nep ON nep.id = xs.net_status
    LEFT JOIN xdsl_splitter_type xst ON xst.id = xs.xdsl_type_id;