CREATE OR REPLACE VIEW UCMDB_TRANSMISSIONLINK_VW AS
SELECT
    transmissionlink.*,
    type.name                                         AS typename,
    type.transmissiontechnology                       AS technology,
    type.dtype                                        AS type_dtype,
    ne1.name                                          AS node1name,
    ne1.objectid                                      AS node1,
    ne1.node_type                                     AS node1type,
    ne1.model                                         AS node1model,
    ne1.manufacturer AS node1manufacturer,
    ne2.manufacturer AS node2manufacturer,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site2id IS NOT NULL THEN
                        site2.objectid
                    ELSE
                        ne2.site_objectid
                END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN
                        site1.objectid
                ELSE
                    ne1.site_objectid
            END
    END                                               AS tosite,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site2id IS NOT NULL THEN
                        site2.siteid
                    ELSE
                        ne2.siteid
                END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN
                        site1.siteid
                ELSE
                    ne1.siteid
            END
    END                                               AS tosite_id,
        CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site2id IS NOT NULL THEN
                        site2.name
                    ELSE
                        ne2.name
                END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN
                        site1.name
                ELSE
                    ne1.name
            END
    END                                               AS tosite_name,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site2id IS NOT NULL THEN
                        site2.latitude
                    ELSE
                        ne2.latitude
                END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN
                        site1.latitude
                ELSE
                    ne1.latitude
            END
    END                                               AS tosite_lat,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site2id IS NOT NULL THEN
                        site2.longitude
                    ELSE
                        ne2.longitude
                END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN
                        site1.longitude
                ELSE
                    ne1.longitude
            END
    END                                               AS tosite_long,
    ne2.name                                          AS node2name,
    ne2.objectid                                      AS node2,
    ne2.node_type                                     AS node2type,
    ne2.model                                         AS node2model,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site1id IS NOT NULL THEN
                        site1.objectid
                    ELSE
                        ne1.site_objectid
                END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN
                        site2.objectid
                ELSE
                    ne2.site_objectid
            END
    END                                               AS fromsite,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site1id IS NOT NULL THEN
                        site1.siteid
                    ELSE
                        ne1.siteid
                END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN
                        site2.siteid
                ELSE
                    ne2.siteid
            END
    END                                               AS fromsite_id,
      CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site1id IS NOT NULL THEN
                        site1.name
                    ELSE
                        ne1.name
                END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN
                        site2.name
                ELSE
                    ne2.name
            END
    END                                               AS fromsite_name,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site1id IS NOT NULL THEN
                        site1.latitude
                    ELSE
                        ne1.latitude
                END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN
                        site2.latitude
                ELSE
                    ne2.latitude
            END
    END                                               AS fromsite_lat,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site1id IS NOT NULL THEN
                        site1.longitude
                    ELSE
                        ne1.longitude
                END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN
                        site2.longitude
                ELSE
                    ne2.longitude
            END
    END                                               AS fromsite_long,
    ni1.interfacename                                 AS nodeinterface1name,
    ni2.interfacename                                 AS nodeinterface2name,
    ni1.interfacetype                                 As nodeinterface1type,
    ni2.interfacetype                                 AS nodeinterface2type,
    
    manufacturer.name                                 AS manufacturer,
    type.maxe1capacity                                AS maxe1capacity,
    boardtype1.boardtypecode                          AS board1type,
    board1.terminalid                                 AS board1terminalid,
    board1.nodeboardid                                AS board1id,
    boardtype1.boardtypecode
    || ' '
    || nc1.cabinetindex
    || '_'
    || nsh1.shelfindex
    || '_'
    || ns1.slotindex
    || '_'
    || board1.boardindexonslot                        AS board1_caption,
    board1.farendid                                   AS board1farendid,
    boardtype2.boardtypecode                          AS board2type,
    board2.terminalid                                 AS board2terminalid,
    board2.nodeboardid                                AS board2id,
    boardtype2.boardtypecode
    || ' '
    || nc2.cabinetindex
    || '_'
    || nsh2.shelfindex
    || '_'
    || ns2.slotindex
    || '_'
    || board2.boardindexonslot                        AS board2_caption,
    board2.farendid                                   AS board2farendid,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site1id IS NOT NULL THEN
                        site1_zone.object_id
                    ELSE
                        ne1.zone_objectid
                END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN
                        site2_zone.object_id
                ELSE
                    ne2.zone_objectid
            END
    END                                               AS fromzone,
    CASE
        WHEN ne1.siteid = lxlink.site1id THEN
                CASE
                    WHEN lxlink.site2id IS NOT NULL THEN
                        site2_zone.object_id
                    ELSE
                        ne2.zone_objectid
                END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN
                        site1_zone.object_id
                ELSE
                    ne1.zone_objectid
            END
    END                                               AS tozone,
    hub1.objectid                                     AS hubsite1,
    hub2.objectid                                     AS hubsite2,
    ne1.versionid                                     AS versionid,
    nepstatus.name                                    AS nepstatus_name,
    st1.shelftypecode                                 AS shelftype1,
    st2.shelftypecode                                 AS shelftype2,
    concat(nc1.cabinetindex
           || '_'
           || nsh1.shelfindex
           || '_'
           || ns1.slotindex, '_' || board1.boardindexonslot) AS board1index,
    concat(nc2.cabinetindex
           || '_'
           || nsh2.shelfindex
           || '_'
           || ns2.slotindex, '_' || board2.boardindexonslot) AS board2index,
    CASE
        WHEN ktl1.bep1_type IS NOT NULL THEN
            bep1_type
        ELSE
            CASE
                WHEN ktl1.bep2_type IS NOT NULL THEN
                        bep2_type
                ELSE
                    ''
            END
    END                                               AS beptype,
    ni1.logical_port_name                             AS logicalportname1,
    ni2.logical_port_name                             AS logicalportname2,
    CASE
        WHEN board1.isprotection IS NOT NULL THEN
            board1.isprotection
        ELSE
            CASE
                WHEN board2.isprotection IS NOT NULL THEN
                        board2.isprotection
                ELSE
                    NULL
            END
    END                                               AS isprotection,
    type.LinkType as link_type_type 
FROM
    transmissionlink
    LEFT JOIN transmissionlinktype  type ON transmissionlink.linktypeid = type.trlinktypeid
    LEFT JOIN manufacturer          manufacturer ON type.manufacturerid = manufacturer.manufacturerid
    LEFT JOIN LIGHT_NODES_VIEW      ne1 ON transmissionlink.node1id = ne1.node_id
    LEFT JOIN LIGHT_NODES_VIEW      ne2 ON transmissionlink.node2id = ne2.node_id
    LEFT JOIN nodeinterface         ni1 ON transmissionlink.nodeinterface1id = ni1.nodeinterfaceid
    LEFT JOIN nodeinterface         ni2 ON transmissionlink.nodeinterface2id = ni2.nodeinterfaceid
    LEFT JOIN nodeboard             board1 ON board1.nodeboardid = ni1.nodeboardid
    LEFT JOIN nodeboard             board2 ON board2.nodeboardid = ni2.nodeboardid
    LEFT JOIN boardtype             boardtype1 ON board1.boardtypecode = boardtype1.boardtypeid
    LEFT JOIN boardtype             boardtype2 ON board2.boardtypecode = boardtype2.boardtypeid
    LEFT JOIN levelxlink            lxlink ON transmissionlink.lxlinkid = lxlink.lxlinkid
    LEFT JOIN site                  site1 ON site1.siteid = lxlink.site1id
    LEFT JOIN site                  site2 ON site2.siteid = lxlink.site2id
    LEFT JOIN site                  hub1 ON hub1.siteid = site1.parenthubsiteid
    LEFT JOIN site                  hub2 ON hub2.siteid = site2.parenthubsiteid
    LEFT JOIN zone                  site1_zone ON site1_zone.zone_id = site1.zone_id
    LEFT JOIN zone                  site2_zone ON site2_zone.zone_id = site2.zone_id
    LEFT JOIN nepstatus             nepstatus ON nepstatus.id = transmissionlink.net_status
    LEFT JOIN nodeslot              ns1 ON board1.slotid = ns1.slotid
    LEFT JOIN nodeshelf             nsh1 ON ns1.shelfid = nsh1.shelfid
    LEFT JOIN nodeslot              ns2 ON board2.slotid = ns2.slotid
    LEFT JOIN nodeshelf             nsh2 ON ns2.shelfid = nsh2.shelfid
    LEFT JOIN shelftype             st1 ON nsh1.shelftype = st1.shelftypeid
    LEFT JOIN shelftype             st2 ON nsh2.shelftype = st2.shelftypeid
    LEFT JOIN nodecabinet           nc1 ON nsh1.cabinetid = nc1.cabinetid
    LEFT JOIN nodecabinet           nc2 ON nsh2.cabinetid = nc2.cabinetid
    LEFT JOIN kpi_transmission_link ktl1 ON ktl1.trx_id = transmissionlink.trlinkid;