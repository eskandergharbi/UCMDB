CREATE OR REPLACE VIEW Mfs_vw AS SELECT
    mfs.*,
    s.name     AS site_name,
    s.latitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    s.longitude,
    nep.name AS net_status_name
     
FROM
    mfs
    LEFT JOIN mfstype      type ON mfs.mfstypeID = type.mfstypeID
    LEFT JOIN site s ON s.siteid = mfs.siteid
    LEFT JOIN NepStatus    nep ON nep.id = mfs.net_status;
