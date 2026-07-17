CREATE OR REPLACE VIEW ip_ne_view AS
    SELECT
        router.routerid      AS node_id,
        'Router'             AS node_type,
        router.name,
        router.objectid,
        router.versionid,
        router.siteid,
        site.name            AS site_name,
        site.objectid        AS site_objectid,
        site.latitude,
        site.longitude,
        routertype.routertypeid,
        routertype.model,
        routertype.name      AS netype,
        routertype.category  AS typecategory,
        zone.object_id       AS zone_objectid,
        zone.name            AS zone_name,
        zone.zone_id,
        manuf.name           AS manufacturer,
        manuf.manufacturerid AS manufacturerid,
        nep.name             AS status_name,
        NULL                 AS parentnode,
        ncc.technology,
        ncc.domain
    FROM
        router                     router
        LEFT JOIN routertype                 routertype ON router.routertypeid = routertype.routertypeid
        LEFT JOIN manufacturer               manuf ON routertype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site                       site ON router.siteid = site.siteid
        LEFT JOIN zone                       zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus                  nep ON nep.id = router.net_status
        LEFT JOIN nep_catalog_classification ncc ON ncc.nep_node_type = 'Router'
    UNION
    SELECT
        coreelement.coreelementid AS node_id,
        'Core Element'            AS node_type,
        coreelement.name,
        coreelement.objectid,
        coreelement.versionid,
        coreelement.siteid,
        site.name                 AS site_name,
        site.objectid             AS site_objectid,
        site.latitude,
        site.longitude,
        coreelementtype.coreelementtypeid,
        coreelementtype.model,
        coreelementtype.category  AS typecategory,
        coreelementtype.name      AS netype,
        zone.object_id            AS zone_objectid,
        zone.name                 AS zone_name,
        zone.zone_id,
        manuf.name                AS manufacturer,
        manuf.manufacturerid      AS manufacturerid,
        nep.name                  AS status_name,
        NULL                      AS parentnode,
        ncc.technology,
        ncc.domain
    FROM
        coreelement                coreelement
        LEFT JOIN coreelementtype            coreelementtype ON coreelement.coreelementtypeid = coreelementtype.coreelementtypeid
        LEFT JOIN manufacturer               manuf ON coreelementtype.manufacturerid = manuf.manufacturerid
        LEFT JOIN site                       site ON coreelement.siteid = site.siteid
        LEFT JOIN zone                       zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus                  nep ON nep.id = coreelement.net_status
        LEFT JOIN nep_catalog_classification ncc ON ncc.nep_node_type = 'CORE ELEMENT'
    UNION
    SELECT
        ethernet_switch.ethernetswitchid AS node_id,
        'EthernetSwitch'                 AS node_type,
        ethernet_switch.name,
        ethernet_switch.objectid,
        ethernet_switch.versionid,
        ethernet_switch.siteid,
        site.name                        AS site_name,
        site.objectid                    AS site_objectid,
        site.latitude,
        site.longitude,
        type.ethernetswitchtypeid        AS type_id,
        NULL                             AS model,
        type.name                        AS netype,
        NULL                             AS typecategory,
        zone.object_id                   AS zone_objectid,
        zone.name                        AS zone_name,
        zone.zone_id,
        manuf.name                       AS manufacturer,
        manuf.manufacturerid             AS manufacturerid,
        nep.name                         AS status_name,
        NULL                             AS parentnode,
        ncc.technology,
        ncc.domain
    FROM
        ethernetswitch             ethernet_switch
        LEFT JOIN ethernetswitchtype         type ON ethernet_switch.ethernetswitchtypeid = type.ethernetswitchtypeid
        LEFT JOIN manufacturer               manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN site                       site ON ethernet_switch.siteid = site.siteid
        LEFT JOIN zone                       zone ON site.zone_id = zone.zone_id
        LEFT JOIN nepstatus                  nep ON nep.id = ethernet_switch.net_status
        LEFT JOIN nep_catalog_classification ncc ON ncc.nep_node_type = 'EthernetSwitch';