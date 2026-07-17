CREATE OR REPLACE VIEW ne_view AS
         /*------------------------------BTS---------------------------------------*/

    SELECT
        bts.btsid                AS node_id,
        CASE
            WHEN bts.dtype = 'Bts' THEN
                'BTS'
            ELSE
                'Role2G'
        END                      AS node_type,
        bts.name,
        bts.objectid,
        bts.versionid,
        NULL                     AS exc_code,
        bts.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        btstype.btstypeid        AS typeid,
        btstype.model            AS model,
        btstype.name             AS type_name,
        CASE
            WHEN bts.dtype = 'Bts' THEN
                'BTS'
            ELSE
                'Role2G'
        END                      AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        bsc.name                 AS parentnode,
        ncc.technology,
        ncc.domain,
        btstype.defaultboardtype AS defaultboardtype
    FROM
        bts          bts
        LEFT JOIN btstype      btstype ON bts.btstypeid = btstype.btstypeid
        LEFT JOIN manufacturer manuf ON btstype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON bts.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = bts.net_status
        LEFT JOIN bsc ON bts.bscid = bsc.bscid
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'BTS'
                 AND ncc.rn = 1
     
      /*------------------------------MDF---------------------------------------*/
    UNION
    SELECT
        mdf.mdfid                AS node_id,
        'MDF'                    AS node_type,
        mdf.name,
        mdf.objectid,
        mdf.versionid,
        mdf.exc_code,
        mdf.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        mdftype.mdftypeid,
        NULL                     AS model,
        mdftype.name             AS type_name,
        mdftype.category         AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        mdftype.defaultboardtype AS defaultboardtype
    FROM
             mdf mdf
        INNER JOIN mdftype      mdftype ON mdf.mdftypeid = mdftype.mdftypeid
        LEFT JOIN manufacturer manuf ON mdftype.manufacturerid = manuf.manufacturerid
        INNER JOIN site         site ON mdf.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = mdf.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'Mdf'
                 AND ncc.rn = 1
                 
               
     /*---------------------------------------------------------------------*/
                 
     /*--------------------- ODF --------------------------------------------*/
    UNION
    SELECT
        odf.odfid                AS node_id,
        'ODF'                    AS node_type,
        odf.name,
        odf.objectid,
        odf.versionid,
        odf.exc_code,
        odf.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        odftype.odftypeid,
        NULL                     AS model,
        odftype.name             AS type_name,
        odftype.category         AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        odftype.defaultboardtype AS defaultboardtype
    FROM
        odf          odf
        LEFT JOIN odftype      odftype ON odf.odftypeid = odftype.odftypeid
        LEFT JOIN manufacturer manuf ON odftype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON odf.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = odf.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'Odf'
                 AND ncc.rn = 1  
     /*----------------------------- ROUTER------------------------------------------*/
    UNION
    SELECT
        router.routerid             AS node_id,
        'Router'                    AS node_type,
        router.name,
        router.objectid,
        router.versionid,
        NULL                        AS exc_code,
        router.siteid,
        site.name                   AS site_name,
        site.objectid               AS site_objectid,
        site.latitude,
        site.longitude,
        routertype.routertypeid,
        routertype.model,
        routertype.name             AS type_name,
        routertype.category         AS typecategory,
        zone.object_id              AS zone_objectid,
        zone.name                   AS zone_name,
        zone.zone_id,
        manuf.name                  AS manufacturer,
        manuf.manufacturerid        AS manufacturerid,
        nep.name                    AS status_name,
        NULL                        AS parentnode,
        ncc.technology,
        ncc.domain,
        routertype.defaultboardtype AS defaultboardtype
    FROM
        router       router
        LEFT JOIN routertype   routertype ON router.routertypeid = routertype.routertypeid
        LEFT JOIN manufacturer manuf ON routertype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON router.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = router.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'Router'
                 AND ncc.rn = 1
    UNION
         /*----------------------------- NodeB------------------------------------------*/

    SELECT
        nodeb.nodebid              AS node_id,
        CASE
            WHEN nodeb.dtype = 'NodeB' THEN
                'NodeB'
            ELSE
                'Role3G'
        END                        AS node_type,
        nodeb.name,
        nodeb.objectid,
        nodeb.versionid,
        NULL                       AS exc_code,
        nodeb.siteid,
        site.name                  AS site_name,
        site.objectid              AS site_objectid,
        site.latitude,
        site.longitude,
        nodebtype.nodebtypeid,
        nodebtype.model,
        nodebtype.name             AS type_name,
        NULL                       AS typecategory,
        zone.object_id             AS zone_objectid,
        zone.name                  AS zone_name,
        zone.zone_id,
        manuf.name                 AS manufacturer,
        manuf.manufacturerid       AS manufacturerid,
        nep.name                   AS status_name,
        rnc.name                   AS parentnode,
        ncc.technology,
        ncc.domain,
        nodebtype.defaultboardtype AS defaultboardtype
    FROM
        nodeb        nodeb
        LEFT JOIN nodebtype    nodebtype ON nodeb.nodebtypeid = nodebtype.nodebtypeid
        LEFT JOIN manufacturer manuf ON nodebtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON nodeb.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = nodeb.net_status
        LEFT JOIN rnc ON nodeb.rncid = rnc.rncid
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'NODEB'
                 AND ncc.rn = 1
    UNION
    SELECT
        enodeb.enodebid             AS node_id,
        CASE
            WHEN enodeb.dtype = 'ENodeB' THEN
                'eNodeB'
            ELSE
                'Role4G'
        END                         AS node_type,
        enodeb.name,
        enodeb.objectid,
        enodeb.versionid,
        NULL                        AS exc_code,
        enodeb.siteid,
        site.name                   AS site_name,
        site.objectid               AS site_objectid,
        site.latitude,
        site.longitude,
        enodebtype.enodebtypeid,
        enodebtype.model,
        enodebtype.name             AS type_name,
        NULL                        AS typecategory,
        zone.object_id              AS zone_objectid,
        zone.name                   AS zone_name,
        zone.zone_id,
        manuf.name                  AS manufacturer,
        manuf.manufacturerid        AS manufacturerid,
        nep.name                    AS status_name,
        NULL                        AS parentnode,
        ncc.technology,
        ncc.domain,
        enodebtype.defaultboardtype AS defaultboardtype
    FROM
        enodeb       enodeb
        LEFT JOIN enodebtype   enodebtype ON enodeb.enodebtypeid = enodebtype.enodebtypeid
        LEFT JOIN manufacturer manuf ON enodebtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON enodeb.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = enodeb.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'ENODEB'
                 AND ncc.rn = 1
    UNION
    SELECT
        ranbsnode.ranbsid              AS node_id,
        'RanBs'                        AS node_type,
        ranbsnode.name,
        ranbsnode.objectid,
        ranbsnode.versionid,
        NULL                           AS exc_code,
        ranbsnode.siteid,
        site.name                      AS site_name,
        site.objectid                  AS site_objectid,
        site.latitude,
        site.longitude,
        ranbsnodetype.ranbstypeid,
        ranbsnodetype.model,
        ranbsnodetype.name             AS type_name,
        NULL                           AS typecategory,
        zone.object_id                 AS zone_objectid,
        zone.name                      AS zone_name,
        zone.zone_id,
        manuf.name                     AS manufacturer,
        manuf.manufacturerid           AS manufacturerid,
        nep.name                       AS status_name,
        NULL                           AS parentnode,
        ncc.technology,
        ncc.domain,
        ranbsnodetype.defaultboardtype AS defaultboardtype
    FROM
        ranbsnode     ranbsnode
        LEFT JOIN ranbsnodetype ranbsnodetype ON ranbsnode.ranbstypeid = ranbsnodetype.ranbstypeid
        LEFT JOIN manufacturer  manuf ON ranbsnodetype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site          site ON ranbsnode.siteid = site.siteid
        LEFT JOIN zone          zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus     nep ON nep.id = ranbsnode.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )             ncc ON ncc.nep_node_type = 'RanBs'
                 AND ncc.rn = 1
    UNION
    SELECT
        bsc.bscid                AS node_id,
        CASE
            WHEN bsc.dtype = 'Bsc' THEN
                'BSC'
            ELSE
                'Role2GController'
        END                      AS node_type,
        bsc.name,
        bsc.objectid,
        bsc.versionid,
        NULL                     AS exc_code,
        bsc.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        bsctype.bsctypeid,
        bsctype.model,
        bsctype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        msc.name                 AS parentnode,
        ncc.technology,
        ncc.domain,
        bsctype.defaultboardtype AS defaultboardtype
    FROM
        bsc          bsc
        LEFT JOIN bsctype      bsctype ON bsc.bsctypeid = bsctype.bsctypeid
        LEFT JOIN manufacturer manuf ON bsctype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON bsc.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = bsc.net_status
        LEFT JOIN msc ON bsc.mscid = msc.mscid
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'BSC'
                 AND ncc.rn = 1
    UNION
    SELECT
        rnc.rncid                AS node_id,
        CASE
            WHEN rnc.dtype = 'Rnc' THEN
                'RNC'
            ELSE
                'Role3GController'
        END                      AS node_type,
        rnc.name,
        rnc.objectid,
        rnc.versionid,
        NULL                     AS exc_code,
        rnc.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        rnctype.rnctypeid,
        rnctype.rnctypemodel,
        rnctype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        msc.name                 AS parentnode,
        ncc.technology,
        ncc.domain,
        rnctype.defaultboardtype AS defaultboardtype
    FROM
        rnc          rnc
        LEFT JOIN rnctype      rnctype ON rnc.rnctypeid = rnctype.rnctypeid
        LEFT JOIN manufacturer manuf ON rnctype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON rnc.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = rnc.net_status
        LEFT JOIN msc ON rnc.mscid = msc.mscid
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'RNC'
                 AND ncc.rn = 1
    UNION
    SELECT
        srancontroller.sranid               AS node_id,
        'SRanController'                    AS node_type,
        srancontroller.name,
        srancontroller.objectid,
        srancontroller.versionid,
        NULL                                AS exc_code,
        srancontroller.siteid,
        site.name                           AS site_name,
        site.objectid                       AS site_objectid,
        site.latitude,
        site.longitude,
        srancontrollertype.srantypeid,
        srancontrollertype.model,
        srancontrollertype.name             AS type_name,
        NULL                                AS typecategory,
        zone.object_id                      AS zone_objectid,
        zone.name                           AS zone_name,
        zone.zone_id,
        manuf.name                          AS manufacturer,
        manuf.manufacturerid                AS manufacturerid,
        nep.name                            AS status_name,
        NULL                                AS parentnode,
        ncc.technology,
        ncc.domain,
        srancontrollertype.defaultboardtype AS defaultboardtype
    FROM
        srancontroller     srancontroller
        LEFT JOIN srancontrollertype srancontrollertype ON srancontroller.srantypeid = srancontrollertype.srantypeid
        LEFT JOIN manufacturer       manuf ON srancontrollertype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site               site ON srancontroller.siteid = site.siteid
        LEFT JOIN zone               zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus          nep ON nep.id = srancontroller.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )                  ncc ON ncc.nep_node_type = 'SRanController'
                 AND ncc.rn = 1

--UNION
--select mfs.mfsid as node_id, 'MFS' as node_type, mfs.name,mfs.objectid,mfs.versionid,mfs.siteid ,site.name as site_name,site.objectid as site_objectid 
--from mfs mfs 
--left join site site on mfs.siteid=site.siteid  --check with bessem at the end of the week

    UNION
    SELECT
        trau.trauid               AS node_id,
        'TRAU'                    AS node_type,
        trau.name,
        trau.objectid,
        trau.versionid,
        NULL                      AS exc_code,
        trau.siteid,
        site.name                 AS site_name,
        site.objectid             AS site_objectid,
        site.latitude,
        site.longitude,
        trautype.trautypeid,
        trautype.trau_type_model,
        trautype.name             AS type_name,
        NULL                      AS typecategory,
        zone.object_id            AS zone_objectid,
        zone.name                 AS zone_name,
        zone.zone_id,
        manuf.name                AS manufacturer,
        manuf.manufacturerid      AS manufacturerid,
        nep.name                  AS status_name,
        NULL                      AS parentnnode,
        ncc.technology,
        ncc.domain,
        trautype.defaultboardtype AS defaultboardtype
    FROM
        trau         trau
        LEFT JOIN trautype     trautype ON trau.trautypeid = trautype.trautypeid
        LEFT JOIN manufacturer manuf ON trautype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON trau.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = trau.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'TRAU'
                 AND ncc.rn = 1
    UNION
    SELECT
        coreelement.coreelementid        AS node_id,
        'COREELEMENT'                    AS node_type,
        coreelement.name,
        coreelement.objectid,
        coreelement.versionid,
        NULL                             AS exc_code,
        coreelement.siteid,
        site.name                        AS site_name,
        site.objectid                    AS site_objectid,
        site.latitude,
        site.longitude,
        coreelementtype.coreelementtypeid,
        coreelementtype.model,
        coreelementtype.name             AS type_name,
        coreelementtype.category         AS typecategory,
        zone.object_id                   AS zone_objectid,
        zone.name                        AS zone_name,
        zone.zone_id,
        manuf.name                       AS manufacturer,
        manuf.manufacturerid             AS manufacturerid,
        nep.name                         AS status_name,
        NULL                             AS parentnode,
        ncc.technology,
        ncc.domain,
        coreelementtype.defaultboardtype AS defaultboardtype
    FROM
        coreelement     coreelement
        LEFT JOIN coreelementtype coreelementtype ON coreelement.coreelementtypeid = coreelementtype.coreelementtypeid
        LEFT JOIN manufacturer    manuf ON coreelementtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site            site ON coreelement.siteid = site.siteid
        LEFT JOIN zone            zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus       nep ON nep.id = coreelement.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )               ncc ON ncc.nep_node_type = 'CORE ELEMENT'
                 AND ncc.rn = 1
    UNION
    SELECT
        msc.mscid                AS node_id,
        'MSC'                    AS node_type,
        msc.name,
        msc.objectid,
        msc.versionid,
        NULL                     AS exc_code,
        msc.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        msctype.msctypeid,
        msctype.model,
        msctype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        msctype.defaultboardtype AS defaultboardtype
    FROM
        msc          msc
        LEFT JOIN msctype      msctype ON msc.msctypeid = msctype.msctypeid
        LEFT JOIN manufacturer manuf ON msctype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON msc.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = msc.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'MSC'
                 AND ncc.rn = 1
    UNION
    SELECT
        mss.mssid                AS node_id,
        'MSS'                    AS node_type,
        mss.name,
        mss.objectid,
        mss.versionid,
        NULL                     AS exc_code,
        mss.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        msstype.msstypeid,
        msstype.model,
        msstype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        msstype.defaultboardtype AS defaultboardtype
    FROM
        mss          mss
        LEFT JOIN msstype      msstype ON mss.msstypeid = msstype.msstypeid
        LEFT JOIN manufacturer manuf ON msstype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON mss.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = mss.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'MSS'
                 AND ncc.rn = 1
    UNION
    SELECT
        mgw.mgwid                AS node_id,
        'MGW'                    AS node_type,
        mgw.name,
        mgw.objectid,
        mgw.versionid,
        NULL                     AS exc_code,
        mgw.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        mgwtype.mgwtypeid,
        mgwtype.model,
        mgwtype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        mgwtype.defaultboardtype AS defaultboardtype
    FROM
        mgw          mgw
        LEFT JOIN mgwtype      mgwtype ON mgw.mgwtypeid = mgwtype.mgwtypeid
        LEFT JOIN manufacturer manuf ON mgwtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON mgw.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = mgw.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'MGW'
                 AND ncc.rn = 1
    UNION
    SELECT
        mme.mmeid                AS node_id,
        'MME'                    AS node_type,
        mme.name,
        mme.objectid,
        mme.versionid,
        NULL                     AS exc_code,
        mme.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        mmetype.mmetypeid,
        mmetype.model,
        mmetype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        mmetype.defaultboardtype AS defaultboardtype
    FROM
        mme          mme
        LEFT JOIN mmetype      mmetype ON mme.mmetypeid = mmetype.mmetypeid
        LEFT JOIN manufacturer manuf ON mmetype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON mme.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = mme.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'MME'
                 AND ncc.rn = 1
    UNION
    SELECT
        sgw.sgwid                AS node_id,
        'SGW'                    AS node_type,
        sgw.name,
        sgw.objectid,
        sgw.versionid,
        NULL                     AS exc_code,
        sgw.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        sgwtype.sgwtypeid,
        sgwtype.model,
        sgwtype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        sgwtype.defaultboardtype AS defaultboardtype
    FROM
        sgw          sgw
        LEFT JOIN sgwtype      sgwtype ON sgw.sgwtypeid = sgwtype.sgwtypeid
        LEFT JOIN manufacturer manuf ON sgwtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON sgw.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = sgw.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'SGW'
                 AND ncc.rn = 1
    UNION
    SELECT
        sgsn.sgsnid               AS node_id,
        'SGSN'                    AS node_type,
        sgsn.name,
        sgsn.objectid,
        sgsn.versionid,
        NULL                      AS exc_code,
        sgsn.siteid,
        site.name                 AS site_name,
        site.objectid             AS site_objectid,
        site.latitude,
        site.longitude,
        sgsntype.sgsntypeid,
        sgsntype.model,
        sgsntype.name             AS type_name,
        NULL                      AS typecategory,
        zone.object_id            AS zone_objectid,
        zone.name                 AS zone_name,
        zone.zone_id,
        manuf.name                AS manufacturer,
        manuf.manufacturerid      AS manufacturerid,
        nep.name                  AS status_name,
        ggsn.name                 AS parentnode,
        ncc.technology,
        ncc.domain,
        sgsntype.defaultboardtype AS defaultboardtype
    FROM
        sgsn         sgsn
        LEFT JOIN sgsntype     sgsntype ON sgsn.sgsntypeid = sgsntype.sgsntypeid
        LEFT JOIN manufacturer manuf ON sgsntype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON sgsn.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = sgsn.net_status
        LEFT JOIN ggsn ON sgsn.ggsnid = ggsn.ggsnid
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'SGSN'
                 AND ncc.rn = 1
    UNION
    SELECT
        ggsn.ggsnid               AS node_id,
        'GGSN'                    AS node_type,
        ggsn.name,
        ggsn.objectid,
        ggsn.versionid,
        NULL                      AS exc_code,
        ggsn.siteid,
        site.name                 AS site_name,
        site.objectid             AS site_objectid,
        site.latitude,
        site.longitude,
        ggsntype.ggsntypeid,
        ggsntype.model,
        ggsntype.name             AS type_name,
        NULL                      AS typecategory,
        zone.object_id            AS zone_objectid,
        zone.name                 AS zone_name,
        zone.zone_id,
        manuf.name                AS manufacturer,
        manuf.manufacturerid      AS manufacturerid,
        nep.name                  AS status_name,
        NULL                      AS parentnode,
        ncc.technology,
        ncc.domain,
        ggsntype.defaultboardtype AS defaultboardtype
    FROM
        ggsn         ggsn
        LEFT JOIN ggsntype     ggsntype ON ggsn.ggsntypeid = ggsntype.ggsntypeid
        LEFT JOIN manufacturer manuf ON ggsntype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON ggsn.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = ggsn.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'GGSN'
                 AND ncc.rn = 1
    UNION
    SELECT
        hss.hssid                AS node_id,
        'HSS'                    AS node_type,
        hss.name,
        hss.objectid,
        hss.versionid,
        NULL                     AS exc_code,
        hss.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        hsstype.hsstypeid,
        hsstype.model,
        hsstype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        hsstype.defaultboardtype AS defaultboardtype
    FROM
        hss          hss
        LEFT JOIN hsstype      hsstype ON hss.hsstypeid = hsstype.hsstypeid
        LEFT JOIN manufacturer manuf ON hsstype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON hss.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = hss.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'HSS'
                 AND ncc.rn = 1
    UNION
    SELECT
        hlr.hlrid                AS node_id,
        'HLR'                    AS node_type,
        hlr.name,
        hlr.objectid,
        hlr.versionid,
        NULL                     AS exc_code,
        hlr.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        hlrtype.hlrtypeid,
        hlrtype.model,
        hlrtype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        hlrtype.defaultboardtype AS defaultboardtype
    FROM
        hlr          hlr
        LEFT JOIN hlrtype      hlrtype ON hlr.hlrtypeid = hlrtype.hlrtypeid
        LEFT JOIN manufacturer manuf ON hlrtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON hlr.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = hlr.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'HLR'
                 AND ncc.rn = 1
    UNION
    SELECT
        pgw.pgwid                AS node_id,
        'PGW'                    AS node_type,
        pgw.name,
        pgw.objectid,
        pgw.versionid,
        NULL                     AS exc_code,
        pgw.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        pgwtype.pgwtypeid        AS type_id,
        pgwtype.model,
        pgwtype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        pgwtype.defaultboardtype AS defaultboardtype
    FROM
        pgw          pgw
        LEFT JOIN pgwtype      pgwtype ON pgw.pgwtypeid = pgwtype.pgwtypeid
        LEFT JOIN manufacturer manuf ON pgwtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON pgw.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = pgw.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'PGW'
                 AND ncc.rn = 1
    UNION
    SELECT
        ipclk.ipclkid              AS node_id,
        'IPCLK'                    AS node_type,
        ipclk.name,
        ipclk.objectid,
        ipclk.versionid,
        NULL                       AS exc_code,
        ipclk.siteid,
        site.name                  AS site_name,
        site.objectid              AS site_objectid,
        site.latitude,
        site.longitude,
        ipclktype.ipclktypeid,
        ipclktype.model,
        ipclktype.name             AS type_name,
        NULL                       AS typecategory,
        zone.object_id             AS zone_objectid,
        zone.name                  AS zone_name,
        zone.zone_id,
        manuf.name                 AS manufacturer,
        manuf.manufacturerid       AS manufacturerid,
        nep.name                   AS status_name,
        NULL                       AS parentnode,
        ncc.technology,
        ncc.domain,
        ipclktype.defaultboardtype AS defaultboardtype
    FROM
        ipclk        ipclk
        LEFT JOIN ipclktype    ipclktype ON ipclk.ipclktypeid = ipclktype.ipclktypeid
        LEFT JOIN manufacturer manuf ON ipclktype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON ipclk.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = ipclk.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'IPCLK'
                 AND ncc.rn = 1
    UNION
    SELECT
        mdu.mduid                AS node_id,
        'MDU'                    AS node_type,
        mdu.name,
        mdu.objectid,
        mdu.versionid,
        mdu.exc_code,
        mdu.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        mdutype.mdutypeid,
        mdutype.model,
        mdutype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        mdutype.defaultboardtype AS defaultboardtype
    FROM
        mdu          mdu
        LEFT JOIN mdutype      mdutype ON mdu.mdutypeid = mdutype.mdutypeid
        LEFT JOIN manufacturer manuf ON mdutype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON mdu.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = mdu.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'MDU'
                 AND ncc.rn = 1
    UNION
    SELECT
        multitechnologyaccess.multitechnologyaccessid AS node_id,
        'MultiTechnologyAccess'                       AS node_type,
        multitechnologyaccess.name,
        multitechnologyaccess.objectid,
        multitechnologyaccess.versionid,
        multitechnologyaccess.exc_code,
        multitechnologyaccess.siteid,
        site.name                                     AS site_name,
        site.objectid                                 AS site_objectid,
        site.latitude,
        site.longitude,
        multitechnologyaccesstype.multitechnologyaccesstypeid,
        multitechnologyaccesstype.model,
        multitechnologyaccesstype.name                AS type_name,
        multitechnologyaccesstype.category            AS typecategory,
        zone.object_id                                AS zone_objectid,
        zone.name                                     AS zone_name,
        zone.zone_id,
        manuf.name                                    AS manufacturer,
        manuf.manufacturerid                          AS manufacturerid,
        nep.name                                      AS status_name,
        NULL                                          AS parentnode,
        ncc.technology,
        ncc.domain,
        multitechnologyaccesstype.defaultboardtype    AS defaultboardtype
    FROM
        multitechnologyaccess     multitechnologyaccess
        LEFT JOIN multitechnologyaccesstype multitechnologyaccesstype ON multitechnologyaccess.multitechnologyaccesstypeid = multitechnologyaccesstype.multitechnologyaccesstypeid
        LEFT JOIN manufacturer              manuf ON multitechnologyaccesstype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site                      site ON multitechnologyaccess.siteid = site.siteid
        LEFT JOIN zone                      zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus                 nep ON nep.id = multitechnologyaccess.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )                         ncc ON ncc.nep_node_type = 'MULTITECHNOLOGYACCESS'
                 AND ncc.rn = 1
    UNION
    SELECT
        idu.iduid                AS node_id,
        'IDU'                    AS node_type,
        idu.name,
        idu.objectid,
        idu.versionid,
        NULL                     AS exc_code,
        idu.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        idutype.idutypeid,
        idutype.model,
        idutype.name             AS type_name,
        idutype.category         AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        idutype.defaultboardtype AS defaultboardtype
    FROM
        idu          idu
        LEFT JOIN idutype      idutype ON idu.idutypeid = idutype.idutypeid
        LEFT JOIN manufacturer manuf ON idutype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON idu.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = idu.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'IDU'
                 AND ncc.rn = 1
    UNION
    SELECT
        wdm.wdmid                AS node_id,
        'WDM'                    AS node_type,
        wdm.name,
        wdm.objectid,
        wdm.versionid,
        NULL                     AS exc_code,
        wdm.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        wdmtype.wdmtypeid,
        wdmtype.model,
        wdmtype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        wdmtype.defaultboardtype AS defaultboardtype
    FROM
        wdm          wdm
        LEFT JOIN wdmtype      wdmtype ON wdm.wdmtypeid = wdmtype.wdmtypeid
        LEFT JOIN manufacturer manuf ON wdmtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON wdm.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = wdm.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'WDM'
                 AND ncc.rn = 1
    UNION
    SELECT
        adm.admid                AS node_id,
        'ADM'                    AS node_type,
        adm.name,
        adm.objectid,
        adm.versionid,
        NULL                     AS exc_code,
        adm.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        admtype.admtypeid,
        admtype.model,
        admtype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        admtype.defaultboardtype AS defaultboardtype
    FROM
        adm          adm
        LEFT JOIN admtype      admtype ON adm.admtypeid = admtype.admtypeid
        LEFT JOIN manufacturer manuf ON admtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON adm.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = adm.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'ADM'
                 AND ncc.rn = 1
    UNION
    SELECT
        optical_splitter.id       AS node_id,
        'Optical_Splitter'        AS node_type,
        optical_splitter.name,
        optical_splitter.objectid,
        optical_splitter.versionid,
        optical_splitter.exc_code AS exc_code,
        optical_splitter.siteid,
        site.name                 AS site_name,
        site.objectid             AS site_objectid,
        site.latitude,
        site.longitude,
        type.id,
        type.model,
        type.name                 AS type_name,
        NULL                      AS typecategory,
        zone.object_id            AS zone_objectid,
        zone.name                 AS zone_name,
        zone.zone_id,
        manuf.name                AS manufacturer,
        manuf.manufacturerid      AS manufacturerid,
        nep.name                  AS status_name,
        NULL                      AS parentnode,
        ncc.technology,
        ncc.domain,
        type.defaultboardtype     AS defaultboardtype
    FROM
        optical_splitter      optical_splitter
        LEFT JOIN optical_splitter_type type ON optical_splitter.osplitter_type_id = type.id
        LEFT JOIN manufacturer          manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN site                  site ON optical_splitter.siteid = site.siteid
        LEFT JOIN zone                  zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus             nep ON nep.id = optical_splitter.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )                     ncc ON ncc.nep_node_type = 'OpticalSplitter'
                 AND ncc.rn = 1
    UNION
    SELECT
        xdsl_splitter.id      AS node_id,
        'XDSL_SPLITTER'       AS node_type,
        xdsl_splitter.name,
        xdsl_splitter.objectid,
        xdsl_splitter.versionid,
        NULL                  AS exc_code,
        xdsl_splitter.siteid,
        site.name             AS site_name,
        site.objectid         AS site_objectid,
        site.latitude,
        site.longitude,
        type.id,
        type.model,
        type.name             AS type_name,
        NULL                  AS typecategory,
        zone.object_id        AS zone_objectid,
        zone.name             AS zone_name,
        zone.zone_id,
        manuf.name            AS manufacturer,
        manuf.manufacturerid  AS manufacturerid,
        nep.name              AS status_name,
        NULL                  AS parentnode,
        ncc.technology,
        ncc.domain,
        type.defaultboardtype AS defaultboardtype
    FROM
        xdsl_splitter      xdsl_splitter
        LEFT JOIN xdsl_splitter_type type ON xdsl_splitter.xdsl_type_id = type.id
        LEFT JOIN manufacturer       manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN site               site ON xdsl_splitter.siteid = site.siteid
        LEFT JOIN zone               zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus          nep ON nep.id = xdsl_splitter.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )                  ncc ON ncc.nep_node_type = 'XdslSplitter'
                 AND ncc.rn = 1
    UNION
    SELECT
        xdsl_box.id           AS node_id,
        'XDSL_BOX'            AS node_type,
        xdsl_box.name,
        xdsl_box.objectid,
        xdsl_box.versionid,
        NULL                  AS exc_code,
        xdsl_box.siteid,
        site.name             AS site_name,
        site.objectid         AS site_objectid,
        site.latitude,
        site.longitude,
        type.id,
        type.model,
        type.name             AS type_name,
        NULL                  AS typecategory,
        zone.object_id        AS zone_objectid,
        zone.name             AS zone_name,
        zone.zone_id,
        manuf.name            AS manufacturer,
        manuf.manufacturerid  AS manufacturerid,
        nep.name              AS status_name,
        NULL                  AS parentnode,
        ncc.technology,
        ncc.domain,
        type.defaultboardtype AS defaultboardtype
    FROM
        xdsl_box      xdsl_box
        LEFT JOIN xdsl_box_type type ON xdsl_box.xdslbox_type_id = type.id
        LEFT JOIN manufacturer  manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN site          site ON xdsl_box.siteid = site.siteid
        LEFT JOIN zone          zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus     nep ON nep.id = xdsl_box.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )             ncc ON ncc.nep_node_type = 'XdslBox'
                 AND ncc.rn = 1
    UNION
    SELECT
        ethernet_switch.ethernetswitchid AS node_id,
        'EthernetSwitch'                 AS node_type,
        ethernet_switch.name,
        ethernet_switch.objectid,
        ethernet_switch.versionid,
        NULL                             AS exc_code,
        ethernet_switch.siteid,
        site.name                        AS site_name,
        site.objectid                    AS site_objectid,
        site.latitude,
        site.longitude,
        type.ethernetswitchtypeid        AS type_id,
        NULL                             AS model,
        type.name                        AS type_name,
        NULL                             AS typecategory,
        zone.object_id                   AS zone_objectid,
        zone.name                        AS zone_name,
        zone.zone_id,
        manuf.name                       AS manufacturer,
        manuf.manufacturerid             AS manufacturerid,
        nep.name                         AS status_name,
        NULL                             AS parentnode,
        ncc.technology,
        ncc.domain,
        type.defaultboardtype            AS defaultboardtype
    FROM
        ethernetswitch     ethernet_switch
        LEFT JOIN ethernetswitchtype type ON ethernet_switch.ethernetswitchtypeid = type.ethernetswitchtypeid
        LEFT JOIN manufacturer       manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN site               site ON ethernet_switch.siteid = site.siteid
        LEFT JOIN zone               zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus          nep ON nep.id = ethernet_switch.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )                  ncc ON ncc.nep_node_type = 'EthernetSwitch'
                 AND ncc.rn = 1
    UNION
    SELECT
        ont.id                   AS node_id,
        'ONT'                    AS node_type,
        ont.name,
        ont.objectid,
        ont.versionid,
        ont.exc_code,
        ont.siteid,
        site.name                AS site_name,
        site.objectid            AS site_objectid,
        site.latitude,
        site.longitude,
        onttype.onttypeid        AS typeid,
        onttype.model,
        onttype.name             AS type_name,
        NULL                     AS typecategory,
        zone.object_id           AS zone_objectid,
        zone.name                AS zone_name,
        zone.zone_id,
        manuf.name               AS manufacturer,
        manuf.manufacturerid     AS manufacturerid,
        nep.name                 AS status_name,
        NULL                     AS parentnode,
        ncc.technology,
        ncc.domain,
        onttype.defaultboardtype AS defaultboardtype
    FROM
        ont          ont
        LEFT JOIN onttype      onttype ON ont.ont_type_id = onttype.onttypeid
        LEFT JOIN manufacturer manuf ON onttype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON ont.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = ont.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'ONT'
                 AND ncc.rn = 1
    UNION
    SELECT
        gnodeb.gnodebid             AS node_id,
        'gNodeB'                    AS node_type,
        gnodeb.name,
        gnodeb.objectid,
        gnodeb.versionid,
        NULL                        AS exc_code,
        gnodeb.siteid,
        site.name                   AS site_name,
        site.objectid               AS site_objectid,
        site.latitude,
        site.longitude,
        gnodebtype.gnodebtypeid     AS typeid,
        gnodebtype.model,
        gnodebtype.name             AS type_name,
        NULL                        AS typecategory,
        zone.object_id              AS zone_objectid,
        zone.name                   AS zone_name,
        zone.zone_id,
        manuf.name                  AS manufacturer,
        manuf.manufacturerid        AS manufacturerid,
        nep.name                    AS status_name,
        NULL                        AS parentnode,
        ncc.technology,
        ncc.domain,
        gnodebtype.defaultboardtype AS defaultboardtype
    FROM
        gnodeb       gnodeb
        LEFT JOIN gnodebtype   gnodebtype ON gnodeb.gnodebtypeid = gnodebtype.gnodebtypeid
        LEFT JOIN manufacturer manuf ON gnodebtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site         site ON gnodeb.siteid = site.siteid
        LEFT JOIN zone         zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus    nep ON nep.id = gnodeb.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )            ncc ON ncc.nep_node_type = 'GNODEB'
                 AND ncc.rn = 1
                 
                 UNION
    SELECT
        atmswitch.atmswitchid           AS node_id,
        'ATMSwitch'            AS node_type,
        atmswitch.name,
        atmswitch.objectid,
        atmswitch.versionid,
        NULL                  AS exc_code,
        atmswitch.siteid,
        site.name             AS site_name,
        site.objectid         AS site_objectid,
        site.latitude,
        site.longitude,
        type.atmswitchtypeid,
        type.model,
        type.name             AS type_name,
        NULL                  AS typecategory,
        zone.object_id        AS zone_objectid,
        zone.name             AS zone_name,
        zone.zone_id,
        manuf.name            AS manufacturer,
        manuf.manufacturerid  AS manufacturerid,
        nep.name              AS status_name,
        NULL                  AS parentnode,
        ncc.technology,
        ncc.domain,
        type.defaultboardtype AS defaultboardtype
    FROM
        atmswitch      atmswitch
        LEFT JOIN atmswitchtype type ON atmswitch.atmswitchtypeid = type.atmswitchtypeid
        LEFT JOIN manufacturer  manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN site          site ON atmswitch.siteid = site.siteid
        LEFT JOIN zone          zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus     nep ON nep.id = atmswitch.net_status
        LEFT JOIN (
            SELECT
                nccl.*,
                ROW_NUMBER()
                OVER(PARTITION BY nccl.nep_node_type
                     ORDER BY
                         nccl.nep_node_type
                ) AS rn
            FROM
                nep_catalog_classification nccl
            WHERE
                nccl.nep_node_type IS NOT NULL
        )             ncc ON ncc.nep_node_type = 'ATM_SWITCH'
                 AND ncc.rn = 1 ;