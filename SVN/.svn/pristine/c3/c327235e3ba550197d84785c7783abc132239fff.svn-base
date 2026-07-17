CREATE OR REPLACE VIEW UCMDB_MULTIPLEXING_RATIO_VW AS
SELECT 
	AdmID as id,
    objectid,
    SiteID,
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
IduID as id,
    objectid,
    SiteID,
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
RouterID as id,
    objectid,
    SiteID,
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
ethernetswitchID as id,
    objectid,
    SiteID,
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
AtmSwitchID as id,
    objectid,
    SiteID,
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