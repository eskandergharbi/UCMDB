CREATE OR REPLACE VIEW Dxx_Configuration_VW AS 
SELECT
    Dxx.*,
    s.name AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name AS type_name,
    manuf.name AS manufacturer_name,
    nep.name AS net_status_name,
    T.TRAFFICID,
    T.TRAFFICNAME,
    T.NODEID,
    T.TS0, T.TS1, T.TS2, T.TS3, T.TS4, T.TS5, T.TS6, T.TS7, T.TS8, T.TS9,
    T.TS10, T.TS11, T.TS12, T.TS13, T.TS14, T.TS15, T.TS16, T.TS17, T.TS18, T.TS19,
    T.TS20, T.TS21, T.TS22, T.TS23, T.TS24, T.TS25, T.TS26, T.TS27, T.TS28, T.TS29,
    T.TS30, T.TS31
    
FROM
    Dxx
    LEFT JOIN site s ON s.siteid = Dxx.siteid
    LEFT JOIN DxxType type ON Dxx.DxxTYPEID = type.DxxTYPEID
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN TrafficUnit T ON Dxx.NET_STATUS = T.NET_STATUS
    LEFT JOIN NepStatus    nep ON nep.id = Dxx.net_status
WHERE 
    T.TS0 LIKE '%~chan%' OR T.TS1 LIKE '%~chan%' OR T.TS2 LIKE '%~chan%' OR T.TS3 LIKE '%~chan%' OR 
    T.TS4 LIKE '%~chan%' OR T.TS5 LIKE '%~chan%' OR T.TS6 LIKE '%~chan%' OR T.TS7 LIKE '%~chan%' OR 
    T.TS8 LIKE '%~chan%' OR T.TS9 LIKE '%~chan%' OR T.TS10 LIKE '%~chan%' OR T.TS11 LIKE '%~chan%' OR 
    T.TS12 LIKE '%~chan%' OR T.TS13 LIKE '%~chan%' OR T.TS14 LIKE '%~chan%' OR T.TS15 LIKE '%~chan%' OR 
    T.TS16 LIKE '%~chan%' OR T.TS17 LIKE '%~chan%' OR T.TS18 LIKE '%~chan%' OR T.TS19 LIKE '%~chan%' OR 
    T.TS20 LIKE '%~chan%' OR T.TS21 LIKE '%~chan%' OR T.TS22 LIKE '%~chan%' OR T.TS23 LIKE '%~chan%' OR 
    T.TS24 LIKE '%~chan%' OR T.TS25 LIKE '%~chan%' OR T.TS26 LIKE '%~chan%' OR T.TS27 LIKE '%~chan%' OR 
    T.TS28 LIKE '%~chan%' OR T.TS29 LIKE '%~chan%' OR T.TS30 LIKE '%~chan%' OR T.TS31 LIKE '%~chan%';
