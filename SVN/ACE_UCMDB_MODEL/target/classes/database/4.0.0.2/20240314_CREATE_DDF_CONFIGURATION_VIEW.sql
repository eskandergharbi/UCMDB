CREATE OR REPLACE VIEW DDF_CONFIGURATION_VW AS 
SELECT
    gd.name AS DDF_NAME,
    gd.versionid,
    gd.DFDID,
    dc.name AS CABINET_NAME,
    dct.ROWSIZE AS CABINET_ROWSIZE,
    dct.COLUMNSIZE,
    dct.NAME AS CABINET_TYPE_NAME,
    m.NAME AS MAGAZINE_NAME,
    m.MAGAZINETYPE AS MAGAZINE_TYPE,
    m.ROWSIZE AS MAGAZINE_ROWSIZE,
    m.PORTTYPE,
    m.STARTCOLUMNINDEX,
    m.STARTROWINDEX,
    m.COLUMNSIZE AS MAGAZINE_COLUMN_SIZE,
    m.CONNECTORTYPE,
    dp.*,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.SITEID,
    s.OBJECTID,
    nep.name AS net_status_name,
    nv.OBJECTID AS NE_OBJECTID,
    nv.NODE_TYPE AS NE_NODE_TYPE
    
FROM
    GsmDfd gd
    LEFT JOIN DdfCabinet dc ON dc.DDFID = gd.DFDID
    LEFT JOIN Magazine m ON m.CABINETID = dc.CABINETID
    LEFT JOIN DdfPort dp ON dp.MAGAZINEID = m.MAGAZINEID
    LEFT JOIN DdfCABINETTYPE dct ON dct.ID = dc.CABINETTYPEID
    LEFT JOIN site         s ON s.siteid = gd.siteid
    LEFT JOIN NepStatus    nep ON nep.id = gd.net_status
    LEFT JOIN ne_view nv ON nv.NODE_ID = dp.NODEID;
