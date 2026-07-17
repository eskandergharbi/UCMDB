CREATE OR REPLACE VIEW DDF_CONNECTIVITY_VW AS 
SELECT
    gd.*,
    dc.name AS cabinet_name,
    ma.name AS magazine_name,
    ma.nodeId,
    dp.portName,
    dp.CONNECTEDPORTID,
    CASE
        WHEN dp.rowIndex IS NULL AND dp.columnIndex IS NULL THEN NULL
        WHEN dp.rowIndex IS NULL THEN TO_CHAR(dp.columnIndex)
        WHEN dp.columnIndex IS NULL THEN TO_CHAR(dp.rowIndex)
        ELSE TO_CHAR(dp.rowIndex) || '-' || TO_CHAR(dp.columnIndex)
    END AS DDF_Port2,
    s.name AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    nep.name AS net_status_name,
    dct.name AS type_name
    
FROM
    GsmDfd gd
    LEFT JOIN site s ON s.siteid = gd.siteid
    LEFT JOIN DdfCabinet dc ON dc.DDFID = gd.DFDID
    LEFT JOIN MAGAZINE ma ON ma.CABINETID = dc.CABINETID
    LEFT JOIN DdfPort dp ON dp.MAGAZINEID = ma.MAGAZINEID
    LEFT JOIN NepStatus nep ON nep.id = gd.net_status
    LEFT JOIN DdfCabinetType dct ON dct.NET_STATUS = gd.NET_STATUS;
