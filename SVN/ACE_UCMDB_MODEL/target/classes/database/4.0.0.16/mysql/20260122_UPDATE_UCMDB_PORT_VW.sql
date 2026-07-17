CREATE OR REPLACE VIEW ucmdb_port_vw AS
    SELECT
        LIGHT_NODES_VIEW.node_id                   AS node_id,
        NB.nodeboardid,
        TYPE.boardtypecode,
        CONCAT(NB.nodeboardid,'/', PORT.port_index) AS id,
        NULL							  AS nodeinterfaceid,
        NULL                              AS ipdataid,
        CONCAT(
            CAB.cabinetindex,
            '/',
            NODESHELF.shelfindex,
            '/',
            NODESLOT.slotindex,
            '/',
            NB.boardindexonslot,
            '/',
            PORT. port_index
        )                                 AS node_index,
        LIGHT_NODES_VIEW. objectid                  AS node_object_id,
        LIGHT_NODES_VIEW.versionid,
        LIGHT_NODES_VIEW.name                      AS node_name,
        'NodeInterface'                   AS asset_type,
        LIGHT_NODES_VIEW.typecategory              AS type_category,
        NULL                              AS technology,
        LIGHT_NODES_VIEW.node_type                 AS node_type,
        SITE.objectid                     AS site_id,
        SITE. name                         AS site_name,
        Z.name                            AS zone_name,
        NULL                              AS serial_number,
        NULL                              AS dumps_serial_number,
        NULL                              AS realportname,
        CONCAT(
            PORT.port_type,
            ' ',
            CAB.cabinetindex,
            '/',
            NODESHELF.shelfindex,
            '/',
            NODESLOT.slotindex,
            '/',
            NB.boardindexonslot,
            '/',
            PORT.port_index
        )                                 AS port_caption,
        PORT.port_type                    AS model_identifier,
        CAB.issuenumber,
        CAB.cabinetindex                  AS cabinetindex,
        NODESLOT. slotindex                AS slotindex,
        PORT.port_index                   AS interfaceindex,
        CONCAT(
            PORT. port_type,
            ' ',
            CAB.cabinetindex,
            '/',
            NODESHELF.shelfindex,
            '/',
            NODESLOT.slotindex,
            '/',
            NB.boardindexonslot,
            '/',
            PORT. port_index
        )                                 AS interfacename,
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
        PORT.port_caption                 AS caption,
        NULL                              AS adminstatus,
        NULL                              AS station_name,
        NULL                              AS physical_interface,
        NULL                              AS logical_interface,
        NODESHELF. shelfindex              AS shelfindex,
        PORT.port_type                    AS interfacetype,
        SITE. parenthubsiteid              AS hub_site_id,
        NULL                              AS dtype,
        NULL                              AS tr_link_id,
        NULL                              AS NODEINTERFACESTATUSID
    FROM
        NODEBOARD NB
        INNER JOIN BOARDTYPE       TYPE ON NB.boardtypecode = TYPE.boardtypeid
        INNER JOIN BOARDTYPE_PORTS PORT ON PORT.board_type_id = TYPE.boardtypeid
        INNER JOIN NODESLOT ON NODESLOT.slotid = NB.slotid
        INNER JOIN NODESHELF ON NODESHELF.shelfid = NODESLOT.shelfid
        INNER JOIN NODECABINET     CAB ON CAB. cabinetid = NODESHELF.cabinetid
        INNER JOIN LIGHT_NODES_VIEW ON LIGHT_NODES_VIEW. node_id = CAB.nodeid
        LEFT JOIN SITE ON SITE.siteid = LIGHT_NODES_VIEW.siteid
        LEFT JOIN ZONE            Z ON Z.zone_id = SITE.zone_id
    WHERE
        CONCAT(NB. nodeboardid, PORT.port_index) NOT IN (
            SELECT
                CONCAT(NB. nodeboardid, NODEINTERFACE.interfaceindex)
            FROM
                NODEINTERFACE
                INNER JOIN NODEBOARD           NB ON NB. nodeboardid = NODEINTERFACE.nodeboardid
                INNER JOIN NODESLOT ON NODESLOT.slotid = NB.slotid
                INNER JOIN NODESHELF ON NODESHELF.shelfid = NODESLOT.shelfid
                INNER JOIN NODECABINET         CAB ON CAB.cabinetid = NODESHELF.cabinetid
                INNER JOIN LIGHT_NODES_VIEW ON LIGHT_NODES_VIEW.node_id = CAB.nodeid
                LEFT JOIN SITE ON SITE.siteid = LIGHT_NODES_VIEW.siteid
                LEFT JOIN ZONE                Z ON Z.zone_id = SITE. zone_id
                LEFT JOIN BOARDTYPE ON BOARDTYPE.boardtypeid = NB.boardtypecode
                LEFT JOIN NODEINTERFACESTATUS NIS ON NODEINTERFACE.nodeinterfacestatusid = NIS.id
        )

    UNION

    SELECT
        LIGHT_NODES_VIEW.node_id                        AS node_id,
        NB.nodeboardid,
        BOARDTYPE.boardtypecode,
        NODEINTERFACE.nodeinterfaceid          AS id,
        nodeinterface.nodeinterfaceid         AS nodeinterfaceid,
        NODEINTERFACE.ipdataid                 AS ipdataid,
        CONCAT(
            CAB.cabinetindex,
            '/',
            NODESHELF.shelfindex,
            '/',
            NODESLOT.slotindex,
            '/',
            NB.boardindexonslot,
            '/',
            NODEINTERFACE.interfaceindex
        )                                      AS node_index,
        LIGHT_NODES_VIEW.objectid                       AS node_object_id,
        LIGHT_NODES_VIEW. versionid,
        LIGHT_NODES_VIEW.name                           AS node_name,
        'NodeInterface'                        AS asset_type,
        LIGHT_NODES_VIEW.typecategory                   AS type_category,
        NULL                                   AS technology,
        LIGHT_NODES_VIEW.node_type                      AS node_type,
        SITE.objectid                          AS site_id,
        SITE. name                              AS site_name,
        Z.name                                 AS zone_name,
        NODEINTERFACE.serial                   AS serial_number,
        NODEINTERFACE.dumps_serial_number      AS dumps_serial_number,
        NODEINTERFACE.realportname             AS realportname,
        CASE
            WHEN NODEINTERFACE.realportname IS NOT NULL THEN
                NODEINTERFACE.realportname
            ELSE
                CONCAT(
                    NODEINTERFACE. interfacetype,
                    CAB.cabinetindex,
                    '/',
                    NODESHELF.shelfindex,
                    '/',
                    NODESLOT.slotindex,
                    '/',
                    NB.boardindexonslot,
                    '/',
                    NODEINTERFACE. interfaceindex
                )
        END                                    AS port_caption,
        NODEINTERFACE. interfacetype            AS model_identifier,
        CAB.issuenumber,
        CAB. cabinetindex                       AS cabinetindex,
        NODESLOT.slotindex                     AS slotindex,
        NODEINTERFACE.interfaceindex           AS interfaceindex,
        NODEINTERFACE.interfacename            AS interfacename,
        NODEINTERFACE.frequency                AS frequency,
        NODEINTERFACE. lambdaname               AS lambdaname,
        CASE NODEINTERFACE.nodestate
            WHEN 1 THEN 'UP'
            WHEN 2 THEN 'DOWN'
            WHEN 3 THEN 'DOWNDISABLED'
            WHEN 4 THEN 'DOWNNOTCONNECTED'
            WHEN 5 THEN 'DOWNMONITORING'
            WHEN 6 THEN 'DOWNERRDISABLED'
            WHEN 7 THEN 'DOWNFAULTY'
            ELSE 'UP'
        END                                    AS nodestate,
        CAST(NODEINTERFACE.vlanid AS CHAR)          AS vlanid,
        CAST(NODEINTERFACE. cvlanid AS CHAR)         AS cvlanid,
        CAST(NODEINTERFACE.vlansettrunk AS CHAR)    AS vlansettrunk,
        CAST(NODEINTERFACE.physicaladdress AS CHAR) AS mac,
        NODEINTERFACE.externalstatedescription AS externalstate,
        NODEINTERFACE.possiblelevel            AS possiblelevel,
        NIS.name                               AS interfacestatus,
        NODEINTERFACE.sfpdescription           AS sfpdescription,
        NB.caption                             AS caption,
        CASE NODEINTERFACE.adminstatus
            WHEN 1 THEN 'Shutdown'
            WHEN 2 THEN 'NO Shutdown'
            ELSE ''
        END                                    AS adminstatus,
        NODEINTERFACE. station_name             AS station_name,
        NODEINTERFACE. physical_interface       AS physical_interface,
        NODEINTERFACE. logical_interface        AS logical_interface,
        NODESHELF. shelfindex                   AS shelfindex,
        NODEINTERFACE.interfacetype            AS interfacetype,
        SITE.parenthubsiteid                   AS hub_site_id,
        NODEINTERFACE.dtype                    AS dtype,
        CAST(NODEINTERFACE.tr_link_id AS CHAR)      AS tr_link_id,
        NODEINTERFACE.nodeinterfacestatusid    AS NODEINTERFACESTATUSID
    FROM
        NODEINTERFACE
        INNER JOIN NODEBOARD           NB ON NB.nodeboardid = NODEINTERFACE.nodeboardid
        INNER JOIN NODESLOT ON NODESLOT.slotid = NB. slotid
        INNER JOIN NODESHELF ON NODESHELF.shelfid = NODESLOT.shelfid
        INNER JOIN NODECABINET         CAB ON CAB.cabinetid = NODESHELF.cabinetid
        INNER JOIN LIGHT_NODES_VIEW ON LIGHT_NODES_VIEW.node_id = CAB.nodeid
        LEFT JOIN SITE ON SITE.siteid = LIGHT_NODES_VIEW. siteid
        LEFT JOIN ZONE                Z ON Z.zone_id = SITE.zone_id
        LEFT JOIN BOARDTYPE ON BOARDTYPE.boardtypeid = NB.boardtypecode
        LEFT JOIN NODEINTERFACESTATUS NIS ON NODEINTERFACE.nodeinterfacestatusid = NIS.id;