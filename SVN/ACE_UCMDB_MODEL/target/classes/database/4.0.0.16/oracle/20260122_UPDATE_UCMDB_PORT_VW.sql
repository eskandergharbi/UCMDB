CREATE OR REPLACE VIEW ucmdb_port_vw AS
    SELECT
       Light_nodes_view.node_id                   AS node_id,
        nb.nodeboardid,
        type.boardtypecode,
        nb.nodeboardid ||'/'|| port.port_index AS id,
        NULL                              AS ipdataid,
        NULL							  AS nodeinterfaceid,
        cab.cabinetindex
        || '/'
        || nodeshelf.shelfindex
        || '/'
        || nodeslot.slotindex
        || '/'
        || nb.boardindexonslot
        || '/'
        || port.port_index                AS node_index,
       Light_nodes_view.objectid                  AS node_object_id,
       Light_nodes_view.versionid,
       Light_nodes_view.name                      AS node_name,
        'NodeInterface'                   AS asset_type,
       Light_nodes_view.typecategory              AS type_category,
        NULL                              AS technology,
       Light_nodes_view.node_type                 AS node_type,
        site.objectid                     AS site_id,
        site.name                         AS site_name,
        z.name                            AS zone_name,
        NULL                              AS serial_number,
        NULL                              AS dumps_serial_number,
        NULL                              AS realportname,
        port.port_type
        || ' '
        || cab.cabinetindex
        || '/'
        || nodeshelf.shelfindex
        || '/'
        || nodeslot.slotindex
        || '/'
        || nb.boardindexonslot
        || '/'
        || port.port_index                AS port_caption,
        port.port_type                    AS model_identifier,
        cab.issuenumber,
        cab.cabinetindex                  AS cabinetindex,
        nodeslot.slotindex                AS slotindex,
        port.port_index                   AS interfaceindex,
        port.port_type
        || ' '
        || cab.cabinetindex
        || '/'
        || nodeshelf.shelfindex
        || '/'
        || nodeslot.slotindex
        || '/'
        || nb.boardindexonslot
        || '/'
        || port.port_index                AS interfacename,
        NULL                              AS frequency,
        ''                                AS lambdaname,
        ''                                AS nodestate,
        NULL                              AS vlanid,
        NULL                              AS cvlanid,
        NULL                              AS vlansettrunk,
        NULL                              AS mac,
        NULL                              AS externalstate,
        NULL                              AS possiblelevel,
        NULL                              AS interfacestatus,
        NULL                              AS sfpdescription,
        port.port_caption                 AS caption,
        NULL                              AS adminstatus,
        NULL                              AS station_name,
        NULL                              AS physical_interface,
        NULL                              AS logical_interface,     -- DÉJÀ AJOUTÉ
        nodeshelf.shelfindex              AS shelfindex,
        port.port_type                    AS interfacetype,
        site.parenthubsiteid              AS hub_site_id,
        NULL                              AS dtype,
        NULL                              AS tr_link_id,
        NULL                              AS NODEINTERFACESTATUSID
    FROM
             nodeboard nb
        INNER JOIN boardtype       type ON nb.boardtypecode = type.boardtypeid
        INNER JOIN boardtype_ports port ON port.board_type_id = type.boardtypeid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet     cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN Light_nodes_view ON Light_nodes_view.node_id = cab.nodeid
        LEFT JOIN site ON site.siteid = Light_nodes_view.siteid
        LEFT JOIN zone            z ON z.zone_id = site.zone_id
    WHERE
        nb.nodeboardid || port.port_index NOT IN (
            SELECT
                nb.nodeboardid || nodeinterface.interfaceindex
            FROM
                     nodeinterface
                INNER JOIN nodeboard           nb ON nb.nodeboardid = nodeinterface.nodeboardid
                INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
                INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
                INNER JOIN nodecabinet         cab ON cab.cabinetid = nodeshelf.cabinetid
                INNER JOIN Light_nodes_view ON Light_nodes_view.node_id = cab.nodeid
                LEFT JOIN site ON site.siteid = Light_nodes_view.siteid
                LEFT JOIN zone                z ON z.zone_id = site.zone_id
                LEFT JOIN boardtype ON boardtype.boardtypeid = nb.boardtypecode
                LEFT JOIN nodeinterfacestatus nis ON nodeinterface.nodeinterfacestatusid = nis.id
        )

    UNION

    SELECT
       Light_nodes_view.node_id                        AS node_id,
        nb.nodeboardid,
        boardtype.boardtypecode,
        nodeinterface.nodeinterfaceid          AS id,
        nodeinterface.ipdataid                 AS ipdataid,
        nodeinterface.nodeinterfaceid         AS nodeinterfaceid,
        cab.cabinetindex
        || '/'
        || nodeshelf.shelfindex
        || '/'
        || nodeslot.slotindex
        || '/'
        || nb.boardindexonslot
        || '/'
        || nodeinterface.interfaceindex        AS node_index,
       Light_nodes_view.objectid                       AS node_object_id,
       Light_nodes_view.versionid,
       Light_nodes_view.name                           AS node_name,
        'NodeInterface'                        AS asset_type,
       Light_nodes_view.typecategory                   AS type_category,
        NULL                                   AS technology,
       Light_nodes_view.node_type                      AS node_type,
        site.objectid                          AS site_id,
        site.name                              AS site_name,
        z.name                                 AS zone_name,

        nodeinterface.serial                   AS serial_number,
        nodeinterface.dumps_serial_number      AS dumps_serial_number,

        nodeinterface.realportname             AS realportname,

        CASE
            WHEN nodeinterface.realportname IS NOT NULL THEN
                nodeinterface.realportname
            ELSE
                nodeinterface.interfacetype
                || cab.cabinetindex
                || '/'
                || nodeshelf.shelfindex
                || '/'
                || nodeslot.slotindex
                || '/'
                || nb.boardindexonslot
                || '/'
                || nodeinterface.interfaceindex
        END                                    AS port_caption,

        nodeinterface.interfacetype            AS model_identifier,
        cab.issuenumber,
        cab.cabinetindex                       AS cabinetindex,
        nodeslot.slotindex                     AS slotindex,
        nodeinterface.interfaceindex           AS interfaceindex,
        nodeinterface.interfacename            AS interfacename,
        nodeinterface.frequency                AS frequency,
        nodeinterface.lambdaname               AS lambdaname,

        CASE nodeinterface.nodestate
            WHEN 1 THEN 'UP'
            WHEN 2 THEN 'DOWN'
            WHEN 3 THEN 'DOWNDISABLED'
            WHEN 4 THEN 'DOWNNOTCONNECTED'
            WHEN 5 THEN 'DOWNMONITORING'
            WHEN 6 THEN 'DOWNERRDISABLED'
            WHEN 7 THEN 'DOWNFAULTY'
            ELSE 'UP'
        END                                    AS nodestate,

        to_char(nodeinterface.vlanid)          AS vlanid,
        to_char(nodeinterface.cvlanid)         AS cvlanid,
        to_char(nodeinterface.vlansettrunk)    AS vlansettrunk,
        to_char(nodeinterface.physicaladdress) AS mac,
        nodeinterface.externalstatedescription AS externalstate,
        nodeinterface.possiblelevel            AS possiblelevel,
        nis.name                               AS interfacestatus,
        nodeinterface.sfpdescription           AS sfpdescription,
        nb.caption                             AS caption,

        CASE nodeinterface.adminstatus
            WHEN 1 THEN 'Shutdown'
            WHEN 2 THEN 'NO Shutdown'
            ELSE ''
        END                                    AS adminstatus,

        nodeinterface.station_name             AS station_name,
        nodeinterface.physical_interface       AS physical_interface,
        nodeinterface.logical_interface        AS logical_interface,
        nodeshelf.shelfindex                   AS shelfindex,
        nodeinterface.interfacetype            AS interfacetype,
        site.parenthubsiteid                   AS hub_site_id,
        nodeinterface.dtype                    AS dtype,
        to_char(nodeinterface.tr_link_id)      AS tr_link_id,
        nodeinterface.nodeinterfacestatusid    AS NODEINTERFACESTATUSID
    FROM
             nodeinterface
        INNER JOIN nodeboard           nb ON nb.nodeboardid = nodeinterface.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet         cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN Light_nodes_view ON Light_nodes_view.node_id = cab.nodeid
        LEFT JOIN site ON site.siteid = Light_nodes_view.siteid
        LEFT JOIN zone                z ON z.zone_id = site.zone_id
        LEFT JOIN boardtype ON boardtype.boardtypeid = nb.boardtypecode
        LEFT JOIN nodeinterfacestatus nis ON nodeinterface.nodeinterfacestatusid = nis.id;
