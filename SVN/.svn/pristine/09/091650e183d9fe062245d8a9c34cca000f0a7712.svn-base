CREATE OR REPLACE VIEW MME_VW AS SELECT
    mme.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_object_id,
    type.name  AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name,
    op.name    AS operator_name
    
FROM
    mme
    LEFT JOIN site         s ON s.siteid = mme.siteid
    LEFT JOIN mmetype      type ON mme.mmetypeid = type.mmetypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = mme.net_status
    LEFT JOIN operator op ON op.operatorid = mme.operatorid;