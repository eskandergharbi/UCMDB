CREATE OR ALTER VIEW UCMDB_MULTIPLEXING_RATIO_VW
AS
SELECT 
    objectid,
    'ADM' AS netype,
    applymux,
    multiplexingmode,
    multiplexingratio,
    af11muxratio,
    af12muxratio,
    bemuxratio,
    muxparam1,
    muxparam2,
    versionid
FROM adm

UNION ALL

SELECT 
    objectid,
    'IDU' AS netype,
    applymux,
    multiplexingmode,
    multiplexingratio,
    af11muxratio,
    af12muxratio,
    bemuxratio,
    muxparam1,
    muxparam2,
    versionid
FROM idu

UNION ALL

SELECT 
    objectid,
    'Router' AS netype,
    applymux,
    multiplexingmode,
    multiplexingratio,
    af11muxratio,
    af12muxratio,
    bemuxratio,
    muxparam1,
    muxparam2,
    versionid
FROM router

UNION ALL

SELECT 
    objectid,
    'ETHERNETSwitch' AS netype,
    applymux,
    multiplexingmode,
    multiplexingratio,
    af11muxratio,
    af12muxratio,
    bemuxratio,
    muxparam1,
    muxparam2,
    versionid
FROM ethernetswitch

UNION ALL

SELECT 
    objectid,
    'ATMSwitch' AS netype,
    applymux,
    multiplexingmode,
    multiplexingratio,
    af11muxratio,
    af12muxratio,
    bemuxratio,
    muxparam1,
    muxparam2,
    versionid
FROM atmswitch;

