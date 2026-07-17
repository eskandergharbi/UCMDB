CREATE OR REPLACE VIEW UCMDB_MULTIPLEXING_RATIO_VW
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
FROM ADM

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
FROM IDU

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
FROM ROUTER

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
FROM ETHERNETSWITCH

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
FROM ATMSWITCH;

