
DROP VIEW IF EXISTS UCMDB_MULTIPLEXING_RATIO_VW;
CREATE VIEW UCMDB_MULTIPLEXING_RATIO_VW AS
SELECT 
    AdmID AS id,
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
FROM ADM

UNION ALL

SELECT 
    IduID AS id,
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
FROM IDU

UNION ALL

SELECT 
    RouterID AS id,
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
FROM ROUTER

UNION ALL

SELECT
    ethernetswitchID AS id,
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
FROM ETHERNETSWITCH

UNION ALL

SELECT
    AtmSwitchID AS id,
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
FROM ATMSWITCH;
