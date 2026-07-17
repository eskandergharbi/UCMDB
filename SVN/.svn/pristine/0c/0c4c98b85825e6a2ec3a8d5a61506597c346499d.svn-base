CREATE OR REPLACE VIEW ucmdb_light_element_view AS
    SELECT
        optical_splitter.id AS node_id,
        'Optical_Splitter'  AS node_type,
        optical_splitter.name,
        optical_splitter.objectid,
        optical_splitter.versionid,
        type.id             AS type_id,
        type.model          AS model,
        type.name           AS type_name,
        'Optical_Splitter'  AS typecategory
    FROM
        optical_splitter      optical_splitter
        LEFT JOIN optical_splitter_type type ON optical_splitter.osplitter_type_id = type.id
        LEFT JOIN nepstatus             nep ON nep.id = optical_splitter.net_status
    UNION
    SELECT
        xdsl_splitter.id AS node_id,
        'XDSL_SPLITTER'  AS node_type,
        xdsl_splitter.name,
        xdsl_splitter.objectid,
        xdsl_splitter.versionid,
        type.id,
        type.model,
        type.name        AS type_name,
        NULL             AS typecategory
    FROM
        xdsl_splitter      xdsl_splitter
        LEFT JOIN xdsl_splitter_type type ON xdsl_splitter.xdsl_type_id = type.id
        LEFT JOIN nepstatus          nep ON nep.id = xdsl_splitter.net_status
    UNION
    SELECT
        xdsl_box.id AS node_id,
        'XDSL_BOX'  AS node_type,
        xdsl_box.name,
        xdsl_box.objectid,
        xdsl_box.versionid,
        type.id,
        type.model,
        type.name   AS type_name,
        NULL        AS typecategory
    FROM
        xdsl_box      xdsl_box
        LEFT JOIN xdsl_box_type type ON xdsl_box.xdslbox_type_id = type.id
        LEFT JOIN nepstatus     nep ON nep.id = xdsl_box.net_status
    UNION
    SELECT
        mdf.mdfid        AS node_id,
        'MDF'            AS node_type,
        mdf.name,
        mdf.objectid,
        mdf.versionid,
        mdftype.mdftypeid,
        NULL             AS model,
        mdftype.name     AS type_name,
        mdftype.category AS typecategory
    FROM
        mdf       mdf
        LEFT JOIN mdftype   mdftype ON mdf.mdftypeid = mdftype.mdftypeid
        LEFT JOIN nepstatus nep ON nep.id = mdf.net_status
        
                 
               
     /*---------------------------------------------------------------------*/

     /*--------------------- ODF --------------------------------------------*/
    UNION
    SELECT
        odf.odfid         AS node_id,
        'ODF'             AS node_type,
        odf.name,
        odf.objectid,
        odf.versionid,
        odftype.odftypeid AS typeid,
        NULL              AS model,
        odftype.name      AS type_name,
        odftype.category  AS typecategory
    FROM
        odf       odf
        LEFT JOIN odftype   odftype ON odf.odftypeid = odftype.odftypeid
        LEFT JOIN nepstatus nep ON nep.id = odf.net_status
    UNION
    SELECT
        ont.id            AS node_id,
        'ONT'             AS node_type,
        ont.name,
        ont.objectid,
        ont.versionid,
        onttype.onttypeid AS typeid,
        onttype.model     AS model,
        onttype.name      AS type_name,
        NULL              AS typecategory
    FROM
        ont       ont
        LEFT JOIN onttype   onttype ON ont.ont_type_id = onttype.onttypeid
        LEFT JOIN nepstatus nep ON nep.id = ont.net_status
    UNION
    SELECT
        multitechnologyaccess.multitechnologyaccessid AS node_id,
        'MultiTechnologyAccess'                       AS node_type,
        multitechnologyaccess.name,
        multitechnologyaccess.objectid,
        multitechnologyaccess.versionid,
        multitechnologyaccesstype.multitechnologyaccesstypeid,
        multitechnologyaccesstype.model,
        multitechnologyaccesstype.name                AS type_name,
        multitechnologyaccesstype.category            AS typecategory
    FROM
        multitechnologyaccess     multitechnologyaccess
        LEFT JOIN multitechnologyaccesstype multitechnologyaccesstype ON multitechnologyaccess.multitechnologyaccesstypeid = multitechnologyaccesstype.multitechnologyaccesstypeid
        LEFT JOIN nepstatus                 nep ON nep.id = multitechnologyaccess.net_status
    UNION
    SELECT
        fc.id        AS node_id,
        'FoCable'    AS node_type,
        fc.name      AS name,
        fc.name      AS objectid,
        fc.versionid AS versionid,
        fct.id       AS type_id,
        NULL         AS model,
        fct.name     AS type_name,
        'FoCable'    AS typecategory
    FROM
        focable     fc
        LEFT JOIN focabletype fct ON fct.id = fc.focabletypeid
        LEFT JOIN nepstatus   nep ON nep.id = fc.net_status
    UNION
    SELECT
        cc.id                   AS node_id,
        'COAX_CABLE'            AS node_type,
        cc.name                 AS name,
        cc.name                 AS objectid,
        cc.versionid            AS versionid,
        type.coax_cable_type_id AS type_id,
        NULL                    AS model,
        type.name               AS type_name,
        'COAX_CABLE'            AS typecategory
    FROM
        coax_cable      cc
        LEFT JOIN coax_cable_type type ON type.coax_cable_type_id = cc.coax_cable_type_id
        LEFT JOIN nepstatus       nep ON nep.id = cc.net_status
    UNION
    SELECT
        cc.id         AS node_id,
        'CopperCable' AS node_type,
        cc.name       AS name,
        cc.name       AS objectid,
        cc.versionid  AS versionid,
        type.id       AS type_id,
        NULL          AS model,
        type.name     AS type_name,
        'CopperCable' AS typecategory
    FROM
        coppercable     cc
        LEFT JOIN coppercabletype type ON type.id = cc.coppercabletypeid
        LEFT JOIN nepstatus       nep ON nep.id = cc.net_status
    UNION
    SELECT
        bts.btsid         AS node_id,
        CASE
            WHEN bts.dtype = 'Bts' THEN
                'BTS'
            ELSE
                'Role2G'
        END               AS node_type,
        bts.name,
        bts.objectid,
        bts.versionid     AS versionid,
        btstype.btstypeid AS typeid,
        btstype.model     AS model,
        btstype.name      AS type_name,
        CASE
            WHEN bts.dtype = 'Bts' THEN
                'BTS'
            ELSE
                'Role2G'
        END               AS typecategory
    FROM
        bts       bts
        LEFT JOIN btstype   btstype ON bts.btstypeid = btstype.btstypeid
        LEFT JOIN nepstatus nep ON nep.id = bts.net_status
  
     
     /*----------------------------- ROUTER------------------------------------------*/
    UNION
    SELECT
        router.routerid     AS node_id,
        'Router'            AS node_type,
        router.name,
        router.objectid,
        router.versionid,
        routertype.routertypeid,
        routertype.model,
        routertype.name     AS type_name,
        routertype.category AS typecategory
    FROM
        router     router
        LEFT JOIN routertype routertype ON router.routertypeid = routertype.routertypeid
        LEFT JOIN nepstatus  nep ON nep.id = router.net_status
    UNION
         /*----------------------------- NodeB------------------------------------------*/

    SELECT
        nodeb.nodebid  AS node_id,
        CASE
            WHEN nodeb.dtype = 'NodeB' THEN
                'NodeB'
            ELSE
                'Role3G'
        END            AS node_type,
        nodeb.name,
        nodeb.objectid,
        nodeb.versionid,
        nodebtype.nodebtypeid,
        nodebtype.model,
        nodebtype.name AS type_name,
        CASE
            WHEN nodeb.dtype = 'NodeB' THEN
                'NodeB'
            ELSE
                'Role3G'
        END            AS typecategory
    FROM
        nodeb     nodeb
        LEFT JOIN nodebtype nodebtype ON nodeb.nodebtypeid = nodebtype.nodebtypeid
        LEFT JOIN nepstatus nep ON nep.id = nodeb.net_status
    UNION
    SELECT
        enodeb.enodebid AS node_id,
        CASE
            WHEN enodeb.dtype = 'ENodeB' THEN
                'eNodeB'
            ELSE
                'Role4G'
        END             AS node_type,
        enodeb.name,
        enodeb.objectid,
        enodeb.versionid,
        enodebtype.enodebtypeid,
        enodebtype.model,
        enodebtype.name AS type_name,
        CASE
            WHEN enodeb.dtype = 'ENodeB' THEN
                'eNodeB'
            ELSE
                'Role4G'
        END             AS typecategory
    FROM
        enodeb     enodeb
        LEFT JOIN enodebtype enodebtype ON enodeb.enodebtypeid = enodebtype.enodebtypeid
        LEFT JOIN nepstatus  nep ON nep.id = enodeb.net_status
    UNION
    SELECT
        ranbsnode.ranbsid  AS node_id,
        'RanBs'            AS node_type,
        ranbsnode.name,
        ranbsnode.objectid,
        ranbsnode.versionid,
        ranbsnodetype.ranbstypeid,
        ranbsnodetype.model,
        ranbsnodetype.name AS type_name,
        'RanBs'            AS typecategory
    FROM
        ranbsnode     ranbsnode
        LEFT JOIN ranbsnodetype ranbsnodetype ON ranbsnode.ranbstypeid = ranbsnodetype.ranbstypeid
        LEFT JOIN nepstatus     nep ON nep.id = ranbsnode.net_status
    UNION
    SELECT
        bsc.bscid    AS node_id,
        CASE
            WHEN bsc.dtype = 'Bsc' THEN
                'BSC'
            ELSE
                'Role2GController'
        END          AS node_type,
        bsc.name,
        bsc.objectid,
        bsc.versionid,
        bsctype.bsctypeid,
        bsctype.model,
        bsctype.name AS type_name,
        CASE
            WHEN bsc.dtype = 'Bsc' THEN
                'BSC'
            ELSE
                'Role2GController'
        END          AS typecategory
    FROM
        bsc       bsc
        LEFT JOIN bsctype   bsctype ON bsc.bsctypeid = bsctype.bsctypeid
        LEFT JOIN nepstatus nep ON nep.id = bsc.net_status
    UNION
    SELECT
        rnc.rncid    AS node_id,
        CASE
            WHEN rnc.dtype = 'Rnc' THEN
                'RNC'
            ELSE
                'Role3GController'
        END          AS node_type,
        rnc.name,
        rnc.objectid,
        rnc.versionid,
        rnctype.rnctypeid,
        rnctype.rnctypemodel,
        rnctype.name AS type_name,
        CASE
            WHEN rnc.dtype = 'Rnc' THEN
                'RNC'
            ELSE
                'Role3GController'
        END          AS typecategory
    FROM
        rnc       rnc
        LEFT JOIN rnctype   rnctype ON rnc.rnctypeid = rnctype.rnctypeid
        LEFT JOIN nepstatus nep ON nep.id = rnc.net_status
    UNION
    SELECT
        srancontroller.sranid   AS node_id,
        'SRanController'        AS node_type,
        srancontroller.name,
        srancontroller.objectid,
        srancontroller.versionid,
        srancontrollertype.srantypeid,
        srancontrollertype.model,
        srancontrollertype.name AS type_name,
        'SRanController'        AS typecategory
    FROM
        srancontroller     srancontroller
        LEFT JOIN srancontrollertype srancontrollertype ON srancontroller.srantypeid = srancontrollertype.srantypeid
        LEFT JOIN nepstatus          nep ON nep.id = srancontroller.net_status
    UNION
    SELECT
        trau.trauid   AS node_id,
        'TRAU'        AS node_type,
        trau.name,
        trau.objectid,
        trau.versionid,
        trautype.trautypeid,
        trautype.trau_type_model,
        trautype.name AS type_name,
        'TRAU'        AS typecategory
    FROM
        trau      trau
        LEFT JOIN trautype  trautype ON trau.trautypeid = trautype.trautypeid
        LEFT JOIN nepstatus nep ON nep.id = trau.net_status
    UNION
    SELECT
        coreelement.coreelementid AS node_id,
        'COREELEMENT'             AS node_type,
        coreelement.name,
        coreelement.objectid,
        coreelement.versionid,
        coreelementtype.coreelementtypeid,
        coreelementtype.model,
        coreelementtype.name      AS type_name,
        coreelementtype.category  AS typecategory
    FROM
        coreelement     coreelement
        LEFT JOIN coreelementtype coreelementtype ON coreelement.coreelementtypeid = coreelementtype.coreelementtypeid
        LEFT JOIN nepstatus       nep ON nep.id = coreelement.net_status
    UNION
    SELECT
        msc.mscid    AS node_id,
        'MSC'        AS node_type,
        msc.name,
        msc.objectid,
        msc.versionid,
        msctype.msctypeid,
        msctype.model,
        msctype.name AS type_name,
        NULL         AS typecategory
    FROM
        msc          msc
        LEFT JOIN msctype      msctype ON msc.msctypeid = msctype.msctypeid
        LEFT JOIN manufacturer manuf ON msctype.manufacturerid = manuf.manufacturerid
        LEFT JOIN nepstatus    nep ON nep.id = msc.net_status
    UNION
    SELECT
        mss.mssid    AS node_id,
        'MSS'        AS node_type,
        mss.name,
        mss.objectid,
        mss.versionid,
        msstype.msstypeid,
        msstype.model,
        msstype.name AS type_name,
        NULL         AS typecategory
    FROM
        mss       mss
        LEFT JOIN msstype   msstype ON mss.msstypeid = msstype.msstypeid
        LEFT JOIN nepstatus nep ON nep.id = mss.net_status
    UNION
    SELECT
        mgw.mgwid    AS node_id,
        'MGW'        AS node_type,
        mgw.name,
        mgw.objectid,
        mgw.versionid,
        mgwtype.mgwtypeid,
        mgwtype.model,
        mgwtype.name AS type_name,
        NULL         AS typecategory
    FROM
        mgw       mgw
        LEFT JOIN mgwtype   mgwtype ON mgw.mgwtypeid = mgwtype.mgwtypeid
        LEFT JOIN nepstatus nep ON nep.id = mgw.net_status
    UNION
    SELECT
        mme.mmeid    AS node_id,
        'MME'        AS node_type,
        mme.name,
        mme.objectid,
        mme.versionid,
        mmetype.mmetypeid,
        mmetype.model,
        mmetype.name AS type_name,
        NULL         AS typecategory
    FROM
        mme       mme
        LEFT JOIN mmetype   mmetype ON mme.mmetypeid = mmetype.mmetypeid
        LEFT JOIN nepstatus nep ON nep.id = mme.net_status
    UNION
    SELECT
        sgw.sgwid    AS node_id,
        'SGW'        AS node_type,
        sgw.name,
        sgw.objectid,
        sgw.versionid,
        sgwtype.sgwtypeid,
        sgwtype.model,
        sgwtype.name AS type_name,
        NULL         AS typecategory
    FROM
        sgw       sgw
        LEFT JOIN sgwtype   sgwtype ON sgw.sgwtypeid = sgwtype.sgwtypeid
        LEFT JOIN nepstatus nep ON nep.id = sgw.net_status
    UNION
    SELECT
        sgsn.sgsnid   AS node_id,
        'SGSN'        AS node_type,
        sgsn.name,
        sgsn.objectid,
        sgsn.versionid,
        sgsntype.sgsntypeid,
        sgsntype.model,
        sgsntype.name AS type_name,
        NULL          AS typecategory
    FROM
        sgsn      sgsn
        LEFT JOIN sgsntype  sgsntype ON sgsn.sgsntypeid = sgsntype.sgsntypeid
        LEFT JOIN nepstatus nep ON nep.id = sgsn.net_status
    UNION
    SELECT
        ggsn.ggsnid   AS node_id,
        'GGSN'        AS node_type,
        ggsn.name,
        ggsn.objectid,
        ggsn.versionid,
        ggsntype.ggsntypeid,
        ggsntype.model,
        ggsntype.name AS type_name,
        NULL          AS typecategory
    FROM
        ggsn      ggsn
        LEFT JOIN ggsntype  ggsntype ON ggsn.ggsntypeid = ggsntype.ggsntypeid
        LEFT JOIN nepstatus nep ON nep.id = ggsn.net_status
    UNION
    SELECT
        hss.hssid    AS node_id,
        'HSS'        AS node_type,
        hss.name,
        hss.objectid,
        hss.versionid,
        hsstype.hsstypeid,
        hsstype.model,
        hsstype.name AS type_name,
        NULL         AS typecategory
    FROM
        hss       hss
        LEFT JOIN hsstype   hsstype ON hss.hsstypeid = hsstype.hsstypeid
        LEFT JOIN nepstatus nep ON nep.id = hss.net_status
    UNION
    SELECT
        hlr.hlrid    AS node_id,
        'HLR'        AS node_type,
        hlr.name,
        hlr.objectid,
        hlr.versionid,
        hlrtype.hlrtypeid,
        hlrtype.model,
        hlrtype.name AS type_name,
        NULL         AS typecategory
    FROM
        hlr       hlr
        LEFT JOIN hlrtype   hlrtype ON hlr.hlrtypeid = hlrtype.hlrtypeid
        LEFT JOIN nepstatus nep ON nep.id = hlr.net_status
    UNION
    SELECT
        pgw.pgwid         AS node_id,
        'PGW'             AS node_type,
        pgw.name,
        pgw.objectid,
        pgw.versionid,
        pgwtype.pgwtypeid AS type_id,
        pgwtype.model,
        pgwtype.name      AS type_name,
        NULL              AS typecategory
    FROM
        pgw       pgw
        LEFT JOIN pgwtype   pgwtype ON pgw.pgwtypeid = pgwtype.pgwtypeid
        LEFT JOIN nepstatus nep ON nep.id = pgw.net_status
    UNION
    SELECT
        ipclk.ipclkid  AS node_id,
        'IPCLK'        AS node_type,
        ipclk.name,
        ipclk.objectid,
        ipclk.versionid,
        ipclktype.ipclktypeid,
        ipclktype.model,
        ipclktype.name AS type_name,
        NULL           AS typecategory
    FROM
        ipclk     ipclk
        LEFT JOIN ipclktype ipclktype ON ipclk.ipclktypeid = ipclktype.ipclktypeid
        LEFT JOIN nepstatus nep ON nep.id = ipclk.net_status
    UNION
    SELECT
        mdu.mduid    AS node_id,
        'MDU'        AS node_type,
        mdu.name,
        mdu.objectid,
        mdu.versionid,
        mdutype.mdutypeid,
        mdutype.model,
        mdutype.name AS type_name,
        NULL         AS typecategory
    FROM
        mdu       mdu
        LEFT JOIN mdutype   mdutype ON mdu.mdutypeid = mdutype.mdutypeid
        LEFT JOIN nepstatus nep ON nep.id = mdu.net_status
    UNION
    SELECT
        idu.iduid        AS node_id,
        'IDU'            AS node_type,
        idu.name,
        idu.objectid,
        idu.versionid,
        idutype.idutypeid,
        idutype.model,
        idutype.name     AS type_name,
        idutype.category AS typecategory
    FROM
        idu       idu
        LEFT JOIN idutype   idutype ON idu.idutypeid = idutype.idutypeid
        LEFT JOIN nepstatus nep ON nep.id = idu.net_status
    UNION
    SELECT
        wdm.wdmid    AS node_id,
        'WDM'        AS node_type,
        wdm.name,
        wdm.objectid,
        wdm.versionid,
        wdmtype.wdmtypeid,
        wdmtype.model,
        wdmtype.name AS type_name,
        NULL         AS typecategory
    FROM
        wdm       wdm
        LEFT JOIN wdmtype   wdmtype ON wdm.wdmtypeid = wdmtype.wdmtypeid
        LEFT JOIN nepstatus nep ON nep.id = wdm.net_status
    UNION
    SELECT
        adm.admid    AS node_id,
        'ADM'        AS node_type,
        adm.name,
        adm.objectid,
        adm.versionid,
        admtype.admtypeid,
        admtype.model,
        admtype.name AS type_name,
        NULL         AS typecategory
    FROM
        adm       adm
        LEFT JOIN admtype   admtype ON adm.admtypeid = admtype.admtypeid
        LEFT JOIN nepstatus nep ON nep.id = adm.net_status
    UNION
    SELECT
        ethernet_switch.ethernetswitchid AS node_id,
        'EthernetSwitch'                 AS node_type,
        ethernet_switch.name,
        ethernet_switch.objectid,
        ethernet_switch.versionid,
        type.ethernetswitchtypeid        AS type_id,
        NULL                             AS model,
        type.name                        AS type_name,
        NULL                             AS typecategory
    FROM
        ethernetswitch     ethernet_switch
        LEFT JOIN ethernetswitchtype type ON ethernet_switch.ethernetswitchtypeid = type.ethernetswitchtypeid
        LEFT JOIN nepstatus          nep ON nep.id = ethernet_switch.net_status
    UNION
    SELECT
        ont.id            AS node_id,
        'ONT'             AS node_type,
        ont.name,
        ont.objectid,
        ont.versionid,
        onttype.onttypeid AS typeid,
        onttype.model,
        onttype.name      AS type_name,
        NULL              AS typecategory
    FROM
        ont       ont
        LEFT JOIN onttype   onttype ON ont.ont_type_id = onttype.onttypeid
        LEFT JOIN nepstatus nep ON nep.id = ont.net_status
    UNION
    SELECT
        gnodeb.gnodebid         AS node_id,
        'gNodeB'                AS node_type,
        gnodeb.name,
        gnodeb.objectid,
        gnodeb.versionid,
        gnodebtype.gnodebtypeid AS typeid,
        gnodebtype.model,
        gnodebtype.name         AS type_name,
        NULL                    AS typecategory
    FROM
        gnodeb     gnodeb
        LEFT JOIN gnodebtype gnodebtype ON gnodeb.gnodebtypeid = gnodebtype.gnodebtypeid
        LEFT JOIN nepstatus  nep ON nep.id = gnodeb.net_status;

CREATE OR REPLACE VIEW ucmdb_ospconnection_vw AS
    SELECT
        osp_c.*,
        ne_v.name         AS node_1_name,
        ne_v.node_type    AS node_1_type,
        ne_v.typecategory AS node_1_typecategory,
        ne_v.objectid     AS node_1_objectid,
        ne2.name          AS node_2_name,
        ne2.node_type     AS node_2_type,
        ne2.typecategory  AS node_2_typecategory,
        ne2.objectid      AS node_2_objectid,
        status.name       AS status_name
    FROM
             ospconnection osp_c
        INNER JOIN ucmdb_light_element_view ne_v ON osp_c.nodeid = ne_v.node_id
        INNER JOIN ucmdb_light_element_view ne2 ON osp_c.nodeid2 = ne2.node_id
        LEFT JOIN nepstatus         status ON osp_c.net_status = status.id;