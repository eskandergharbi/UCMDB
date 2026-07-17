CREATE OR REPLACE VIEW LIGHT_NODES_VIEW AS

-- BTS
SELECT 
    bts.btsid AS node_id,
    bts.name AS name,
        CASE
            WHEN bts.dtype = 'Bts' THEN
                'BTS'
            ELSE
                'Role2G'
        END                      AS node_type,
    bts.versionid as versionId,
    bts.objectid,
    bts.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    btstype.btstypeid AS type_id,
    btstype.name AS type_name,
    btstype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM bts
LEFT JOIN btstype ON bts.btstypeid = btstype.btstypeid
LEFT JOIN manufacturer manuf ON btstype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON bts.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = bts.net_status

UNION
-- ROUTER
SELECT 
    router.routerid AS node_id,
    router.name AS node_name,
    'Router' AS node_type,
    router.versionid as versionId,
    router.objectid,
    router.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    routertype.routertypeid AS type_id,
    routertype.name AS type_name,
    routertype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM router
LEFT JOIN routertype ON router.routertypeid = routertype.routertypeid
LEFT JOIN manufacturer manuf ON routertype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON router.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = router.net_status

UNION
-- NODEB
SELECT 
    nodeb.nodebid AS node_id,
    nodeb.name AS node_name,
    CASE
           WHEN nodeb.dtype = 'NodeB' THEN
                'NodeB'
            ELSE
                'Role3G'
        END                        AS node_type,
    nodeb.versionid as versionId,
    nodeb.objectid,
    nodeb.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    nodebtype.nodebtypeid AS type_id,
    nodebtype.name AS type_name,
    nodebtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM nodeb
LEFT JOIN nodebtype ON nodeb.nodebtypeid = nodebtype.nodebtypeid
LEFT JOIN manufacturer manuf ON nodebtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON nodeb.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = nodeb.net_status

UNION
-- ENODEB
SELECT 
    enodeb.enodebid AS node_id,
    enodeb.name AS node_name,
        CASE
            WHEN enodeb.dtype = 'ENodeB' THEN
                'eNodeB'
            ELSE
                'Role4G'
        END                         AS node_type,
    enodeb.versionid as versionId,
    enodeb.objectid,
    enodeb.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    enodebtype.enodebtypeid AS type_id,
    enodebtype.name AS type_name,
    enodebtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM enodeb
LEFT JOIN enodebtype ON enodeb.enodebtypeid = enodebtype.enodebtypeid
LEFT JOIN manufacturer manuf ON enodebtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON enodeb.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = enodeb.net_status

UNION
-- ENODEB
SELECT 
    gnodeb.gnodebid AS node_id,
    gnodeb.name AS node_name,
    'gNodeB' AS node_type,
    gnodeb.versionid as versionId,
    gnodeb.objectid,
    gnodeb.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    gnodebtype.gnodebtypeid AS type_id,
    gnodebtype.name AS type_name,
    gnodebtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM gnodeb
LEFT JOIN gnodebtype ON gnodeb.gnodebtypeid = gnodebtype.gnodebtypeid
LEFT JOIN manufacturer manuf ON gnodebtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON gnodeb.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = gnodeb.net_status

UNION
-- SRAN-BS
SELECT 
    ranbsnode.ranbsid AS node_id,
    ranbsnode.name AS node_name,
    'RanBs' AS node_type,
    ranbsnode.versionid as versionId,
    ranbsnode.objectid,
    ranbsnode.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    ranbsnodetype.ranbstypeid AS type_id,
    ranbsnodetype.name AS type_name,
    ranbsnodetype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM ranbsnode
LEFT JOIN ranbsnodetype ON ranbsnode.ranbstypeid = ranbsnodetype.ranbstypeid
LEFT JOIN manufacturer manuf ON ranbsnodetype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON ranbsnode.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = ranbsnode.net_status
UNION
-- BSC
SELECT 
    bsc.bscid AS node_id,
    bsc.name AS node_name,
        CASE
            WHEN bsc.dtype = 'Bsc' THEN
                'BSC'
            ELSE
                'Role2GController'
        END                      AS node_type,
    bsc.versionid as versionId,
    bsc.objectid,
    bsc.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    bsctype.bsctypeid AS type_id,
    bsctype.name AS type_name,
    bsctype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM bsc
LEFT JOIN bsctype ON bsc.bsctypeid = bsctype.bsctypeid
LEFT JOIN manufacturer manuf ON bsctype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON bsc.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = bsc.net_status

UNION
-- RNC
SELECT 
    rnc.rncid AS node_id,
    rnc.name AS node_name,
        CASE
            WHEN rnc.dtype = 'Rnc' THEN
                'RNC'
            ELSE
                'Role3GController'
        END                      AS node_type,
    rnc.versionid as versionId,
    rnc.objectid,
    rnc.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    rnctype.rnctypeid AS type_id,
    rnctype.name AS type_name,
    rnctype.rnctypemodel AS model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM rnc
LEFT JOIN rnctype ON rnc.rnctypeid = rnctype.rnctypeid
LEFT JOIN manufacturer manuf ON rnctype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON rnc.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = rnc.net_status

UNION
-- SRAN CONTROLLER
SELECT 
    srancontroller.sranid AS node_id,
    srancontroller.name AS node_name,
    'SRanController' AS node_type,
    srancontroller.versionid as versionId,
    srancontroller.objectid,
    srancontroller.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    srancontrollertype.srantypeid AS type_id,
    srancontrollertype.name AS type_name,
    srancontrollertype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM srancontroller
LEFT JOIN srancontrollertype ON srancontroller.srantypeid = srancontrollertype.srantypeid
LEFT JOIN manufacturer manuf ON srancontrollertype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON srancontroller.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = srancontroller.net_status

UNION
-- TRAU
SELECT 
    trau.trauid AS node_id,
    trau.name AS node_name,
    'Trau_Board' AS node_type,
    trau.versionid as versionId,
    trau.objectid,
    trau.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    trautype.trautypeid AS type_id,
    trautype.name AS type_name,
    trautype.trau_type_model AS model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM trau
LEFT JOIN trautype ON trau.trautypeid = trautype.trautypeid
LEFT JOIN manufacturer manuf ON trautype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON trau.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = trau.net_status

UNION
-- CORE ELEMENT
SELECT 
    coreelement.coreelementid AS node_id,
    coreelement.name AS node_name,
    'COREELEMENT' AS node_type,
    coreelement.versionid as versionId,
    coreelement.objectid,
    coreelement.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    coreelementtype.coreelementtypeid AS type_id,
    coreelementtype.name AS type_name,
    coreelementtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM coreelement
LEFT JOIN coreelementtype ON coreelement.coreelementtypeid = coreelementtype.coreelementtypeid
LEFT JOIN manufacturer manuf ON coreelementtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON coreelement.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = coreelement.net_status

UNION
-- MSC
SELECT 
    msc.mscid AS node_id,
    msc.name AS node_name,
    'MSC' AS node_type,
    msc.versionid as versionId,
    msc.objectid,
    msc.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    msctype.msctypeid AS type_id,
    msctype.name AS type_name,
    msctype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM msc
LEFT JOIN msctype ON msc.msctypeid = msctype.msctypeid
LEFT JOIN manufacturer manuf ON msctype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON msc.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = msc.net_status
UNION
-- MSS
SELECT 
    mss.mssid AS node_id,
    mss.name AS node_name,
    'MSS' AS node_type,
    mss.versionid as versionId,
    mss.objectid,
    mss.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    msstype.msstypeid AS type_id,
    msstype.name AS type_name,
    msstype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM mss
LEFT JOIN msstype ON mss.msstypeid = msstype.msstypeid
LEFT JOIN manufacturer manuf ON msstype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON mss.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = mss.net_status

UNION
-- MGW
SELECT 
    mgw.mgwid AS node_id,
    mgw.name AS node_name,
    'MGW' AS node_type,
    mgw.versionid as versionId,
    mgw.objectid,
    mgw.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    mgwtype.mgwtypeid AS type_id,
    mgwtype.name AS type_name,
    mgwtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM mgw
LEFT JOIN mgwtype ON mgw.mgwtypeid = mgwtype.mgwtypeid
LEFT JOIN manufacturer manuf ON mgwtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON mgw.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = mgw.net_status

UNION
-- MME
SELECT 
    mme.mmeid AS node_id,
    mme.name AS node_name,
    'MME' AS node_type,
    mme.versionid as versionId,
    mme.objectid,
    mme.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    mmetype.mmetypeid AS type_id,
    mmetype.name AS type_name,
    mmetype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM mme
LEFT JOIN mmetype ON mme.mmetypeid = mmetype.mmetypeid
LEFT JOIN manufacturer manuf ON mmetype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON mme.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = mme.net_status

UNION
-- SGW
SELECT 
    sgw.sgwid AS node_id,
    sgw.name AS node_name,
    'SGW' AS node_type,
    sgw.versionid as versionId,
    sgw.objectid,
    sgw.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    sgwtype.sgwtypeid AS type_id,
    sgwtype.name AS type_name,
    sgwtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM sgw
LEFT JOIN sgwtype ON sgw.sgwtypeid = sgwtype.sgwtypeid
LEFT JOIN manufacturer manuf ON sgwtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON sgw.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = sgw.net_status

UNION
-- SGSN
SELECT 
    sgsn.sgsnid AS node_id,
    sgsn.name AS node_name,
    'SGSN' AS node_type,
    sgsn.versionid as versionId,
    sgsn.objectid,
    sgsn.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    sgsntype.sgsntypeid AS type_id,
    sgsntype.name AS type_name,
    sgsntype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM sgsn
LEFT JOIN sgsntype ON sgsn.sgsntypeid = sgsntype.sgsntypeid
LEFT JOIN manufacturer manuf ON sgsntype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON sgsn.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = sgsn.net_status

UNION
-- GGSN
SELECT 
    ggsn.ggsnid AS node_id,
    ggsn.name AS node_name,
    'GGSN' AS node_type,
    ggsn.versionid as versionId,
    ggsn.objectid,
    ggsn.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    ggsntype.ggsntypeid AS type_id,
    ggsntype.name AS type_name,
    ggsntype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM ggsn
LEFT JOIN ggsntype ON ggsn.ggsntypeid = ggsntype.ggsntypeid
LEFT JOIN manufacturer manuf ON ggsntype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON ggsn.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = ggsn.net_status

UNION
-- HSS
SELECT 
    hss.hssid AS node_id,
    hss.name AS node_name,
    'HSS' AS node_type,
    hss.versionid as versionId,
    hss.objectid,
    hss.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    hsstype.hsstypeid AS type_id,
    hsstype.name AS type_name,
    hsstype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM hss
LEFT JOIN hsstype ON hss.hsstypeid = hsstype.hsstypeid
LEFT JOIN manufacturer manuf ON hsstype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON hss.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = hss.net_status

UNION
-- HLR
SELECT 
    hlr.hlrid AS node_id,
    hlr.name AS node_name,
    'HLR' AS node_type,
    hlr.versionid as versionId,
    hlr.objectid,
    hlr.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    hlrtype.hlrtypeid AS type_id,
    hlrtype.name AS type_name,
    hlrtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM hlr
LEFT JOIN hlrtype ON hlr.hlrtypeid = hlrtype.hlrtypeid
LEFT JOIN manufacturer manuf ON hlrtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON hlr.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = hlr.net_status

UNION
-- PGW
SELECT 
    pgw.pgwid AS node_id,
    pgw.name AS node_name,
    'PGW' AS node_type,
    pgw.versionid as versionId,
    pgw.objectid,
    pgw.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    pgwtype.pgwtypeid AS type_id,
    pgwtype.name AS type_name,
    pgwtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM pgw
LEFT JOIN pgwtype ON pgw.pgwtypeid = pgwtype.pgwtypeid
LEFT JOIN manufacturer manuf ON pgwtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON pgw.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = pgw.net_status

UNION
-- IPCLK
SELECT 
    ipclk.ipclkid AS node_id,
    ipclk.name AS node_name,
    'IP CLOCKS' AS node_type,
    ipclk.versionid as versionId,
    ipclk.objectid,
    ipclk.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    ipclktype.ipclktypeid AS type_id,
    ipclktype.name AS type_name,
    ipclktype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM ipclk
LEFT JOIN ipclktype ON ipclk.ipclktypeid = ipclktype.ipclktypeid
LEFT JOIN manufacturer manuf ON ipclktype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON ipclk.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = ipclk.net_status

UNION
-- MDU
SELECT 
    mdu.mduid AS node_id,
    mdu.name AS node_name,
    'MDU' AS node_type,
    mdu.versionid as versionId,
    mdu.objectid,
    mdu.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    mdutype.mdutypeid AS type_id,
    mdutype.name AS type_name,
    mdutype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM mdu
LEFT JOIN mdutype ON mdu.mdutypeid = mdutype.mdutypeid
LEFT JOIN manufacturer manuf ON mdutype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON mdu.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = mdu.net_status

UNION
-- MULTITECHNOLOGYACCESS
SELECT 
    mta.multitechnologyaccessid AS node_id,
    mta.name AS node_name,
    'MultiTechnologyAccess' AS node_type,
    mta.versionid as versionId,
    mta.objectid,
    mta.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    mtatype.multitechnologyaccesstypeid AS type_id,
    mtatype.name AS type_name,
    mtatype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM multitechnologyaccess mta
LEFT JOIN multitechnologyaccesstype mtatype ON mta.multitechnologyaccesstypeid = mtatype.multitechnologyaccesstypeid
LEFT JOIN manufacturer manuf ON mtatype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON mta.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = mta.net_status

UNION
-- IDU
SELECT 
    idu.iduid AS node_id,
    idu.name AS node_name,
    'IDU' AS node_type,
    idu.versionid as versionId,
    idu.objectid,
    idu.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    idutype.idutypeid AS type_id,
    idutype.name AS type_name,
    idutype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM idu
LEFT JOIN idutype ON idu.idutypeid = idutype.idutypeid
LEFT JOIN manufacturer manuf ON idutype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON idu.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = idu.net_status

UNION
-- WDM
SELECT 
    wdm.wdmid AS node_id,
    wdm.name AS node_name,
    'WDM' AS node_type,
    wdm.versionid as versionId,
    wdm.objectid,
    wdm.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    wdmtype.wdmtypeid AS type_id,
    wdmtype.name AS type_name,
    wdmtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM wdm
LEFT JOIN wdmtype ON wdm.wdmtypeid = wdmtype.wdmtypeid
LEFT JOIN manufacturer manuf ON wdmtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON wdm.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = wdm.net_status

UNION
-- ADM
SELECT 
    adm.admid AS node_id,
    adm.name AS node_name,
    'ADM' AS node_type,
    adm.versionid as versionId,
    adm.objectid,
    adm.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    admtype.admtypeid AS type_id,
    admtype.name AS type_name,
    admtype.model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM adm
LEFT JOIN admtype ON adm.admtypeid = admtype.admtypeid
LEFT JOIN manufacturer manuf ON admtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON adm.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = adm.net_status

UNION

-- MDF
SELECT 
    mdf.mdfid AS node_id,
    mdf.name AS node_name,
    'MDF' AS node_type,
    mdf.versionid AS versionId,
    mdf.objectid,
    mdf.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    mdftype.mdftypeid AS type_id,
    mdftype.name AS type_name,
    NULL as model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM mdf
LEFT JOIN mdftype ON mdf.mdftypeid = mdftype.mdftypeid
LEFT JOIN manufacturer manuf ON mdftype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON mdf.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = mdf.net_status

UNION

-- ODF
SELECT 
    odf.odfid AS node_id,
    odf.name AS node_name,
    'ODF' AS node_type,
    odf.versionid AS versionId,
    odf.objectid,
    odf.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    odftype.odftypeid AS type_id,
    odftype.name AS type_name,
    null as model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM odf
LEFT JOIN odftype ON odf.odftypeid = odftype.odftypeid
LEFT JOIN manufacturer manuf ON odftype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON odf.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = odf.net_status

UNION

-- Optical Splitter
SELECT 
    optical_splitter.id AS node_id,
    optical_splitter.name AS node_name,
    'Optical_Splitter' AS node_type,
    optical_splitter.versionid AS versionId,
    optical_splitter.objectid,
    optical_splitter.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    type.id AS type_id,
    type.name AS type_name,
    NULL AS model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM optical_splitter
LEFT JOIN optical_splitter_type type ON optical_splitter.osplitter_type_id = type.id
LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON optical_splitter.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = optical_splitter.net_status

UNION

-- XDSL_SPLITTER
SELECT 
    xdsls.id AS node_id,
    xdsls.name AS node_name,
    'XDSL_SPLITTER' AS node_type,
    xdsls.versionid AS versionId,
    xdsls.objectid,
    xdsls.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    xdslstype.id AS type_id,
    xdslstype.name AS type_name,
    null as model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM xdsl_splitter xdsls
LEFT JOIN xdsl_splitter_type xdslstype ON xdsls.xdsl_type_id = xdslstype.id
LEFT JOIN manufacturer manuf ON xdslstype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON xdsls.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = xdsls.net_status

UNION

SELECT 
    xdslb.id AS node_id,
    xdslb.name AS node_name,
    'XDSL_SPLITTER' AS node_type,
    xdslb.versionid AS versionId,
    xdslb.objectid,
    xdslb.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    xdslbtype.id AS type_id,
    xdslbtype.name AS type_name,
    null as model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM xdsl_box xdslb
LEFT JOIN xdsl_box_type xdslbtype ON xdslb.xdslbox_type_id = xdslbtype.id
LEFT JOIN manufacturer manuf ON xdslbtype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON xdslb.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = xdslb.net_status

UNION

-- Ethernet switch
SELECT 
    es.ethernetswitchid AS node_id,
    es.name AS node_name,
    'EthernetSwitch' AS node_type,
    es.versionid AS versionId,
    es.objectid,
    es.siteid,
    site.name AS site_name,
    site.objectid AS site_objectid,
    estype.ethernetswitchtypeid AS type_id,
    estype.name AS type_name,
    null as model,
    zone.object_id AS zone_objectid,
    zone.name AS zone_name,
    zone.zone_id AS zone_id,
    NULL AS typecategory,
    manuf.name AS manufacturer,
    manuf.manufacturerid,
    nep.name AS status_name,
    site.latitude,
    site.longitude
FROM EthernetSwitch es
LEFT JOIN EthernetSwitchType estype ON es.ethernetswitchtypeid = estype.ethernetswitchtypeid
LEFT JOIN manufacturer manuf ON estype.manufacturerid = manuf.manufacturerid
LEFT JOIN site ON es.siteid = site.siteid
LEFT JOIN zone ON site.zone_id = zone.zone_id
LEFT JOIN nepstatus nep ON nep.id = es.net_status;