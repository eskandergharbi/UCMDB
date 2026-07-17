CREATE OR REPLACE VIEW XDSL_BOX_VW AS
SELECT DISTINCT
    xb.*,
    s.objectid AS site_objectid,
    s.name as site_name,
    nep.name AS net_status_name,
    xbt.name AS xdsl_box_type_name,
    s.latitude,
    s.longitude

FROM xdsl_box xb
    LEFT JOIN site s ON s.siteid = xb.siteid
    LEFT JOIN nepstatus nep ON nep.id = xb.net_status
    LEFT JOIN xdsl_box_type xbt ON xbt.id = xb.xdslbox_type_id;