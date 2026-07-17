CREATE OR REPLACE VIEW ucmdb_node_interfaces_vw AS
    
--- node interface deduced from catalog
SELECT
        ne_view.node_id                   AS node_id,
        nb.nodeboardid                    AS nodeboardid,
        type.boardtypecode                AS boardtypecode,
        nb.nodeboardid || port.port_index AS id,
        NULL                              AS ipdataid,
        cab.cabinetindex
        || '/'
        || nodeshelf.shelfindex
        || '/'
        || nodeslot.slotindex
        || '/'
        || nb.boardindexonslot
        || '/'
        || port.port_index                AS node_index,
        ne_view.objectid                  AS node_object_id,
        ne_view.versionid,
        ne_view.name                      AS node_name,
        ne_view.node_type                 AS node_type,
        site.objectid                     AS site_id,
        z.name                            AS zone_name,
        NULL                              AS serial_number,
        NULL                              AS realportname,
        port.port_type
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
        cab.cabinetindex                  AS cabinetindex,
        nodeslot.slotindex                AS slotindex,
        port.port_index                   AS interfaceindex,
        NULL                              AS interfacename,
        NULL                              AS vlanid,
        NULL                              AS cvlanid,
        NULL                              AS vlansettrunk,
        NULL                              AS sfpdescription,
        port.port_caption                 AS caption,
        nodeshelf.shelfindex              AS shelfindex,
        port.port_type                    AS interfacetype,
        NULL                              AS dtype
    FROM
             nodeboard nb
        INNER JOIN boardtype       type ON nb.boardtypecode = type.boardtypeid
        INNER JOIN boardtype_ports port ON port.board_type_id = type.boardtypeid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet     cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
        LEFT JOIN site ON site.siteid = ne_view.siteid
        LEFT JOIN zone            z ON z.zone_id = site.zone_id
    WHERE
        nb.nodeboardid || port.port_index NOT IN (
            SELECT
                nb.nodeboardid || nodeinterface.interfaceindex
            FROM
                     nodeinterface
                INNER JOIN nodeboard   nb ON nb.nodeboardid = nodeinterface.nodeboardid
                INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
                INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
                INNER JOIN nodecabinet cab ON cab.cabinetid = nodeshelf.cabinetid
                INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
                LEFT JOIN site ON site.siteid = ne_view.siteid
                LEFT JOIN zone        z ON z.zone_id = site.zone_id
                LEFT JOIN boardtype ON boardtype.boardtypeid = nb.boardtypecode
        )
    UNION
    
    --- physical node interface 
    SELECT
        ne_view.node_id                     AS node_id,
        nb.nodeboardid,
        boardtype.boardtypecode,
        nodeinterface.nodeinterfaceid       AS id,
        nodeinterface.ipdataid              AS ipdataid,
        cab.cabinetindex
        || '/'
        || nodeshelf.shelfindex
        || '/'
        || nodeslot.slotindex
        || '/'
        || nb.boardindexonslot
        || '/'
        || nodeinterface.interfaceindex     AS node_index,
        ne_view.objectid                    AS node_object_id,
        ne_view.versionid,
        ne_view.name                        AS node_name,
        ne_view.node_type                   AS node_type,
        site.objectid                       AS site_id,
        z.name                              AS zone_name,
        nodeinterface.serial                AS serial_number,
        nodeinterface.realportname          AS realportname,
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
        END                                 AS port_caption,
        nodeinterface.interfacetype         AS model_identifier,
        cab.cabinetindex                    AS cabinetindex,
        nodeslot.slotindex                  AS slotindex,
        nodeinterface.interfaceindex        AS interfaceindex,
        nodeinterface.interfacename         AS interfacename,
        to_char(nodeinterface.vlanid)       AS vlanid,
        to_char(nodeinterface.cvlanid)      AS cvlanid,
        to_char(nodeinterface.vlansettrunk) AS vlansettrunk,
        nodeinterface.sfpdescription        AS sfpdescription,
        nb.caption                          AS caption,
        nodeshelf.shelfindex                AS shelfindex,
        nodeinterface.interfacetype         AS interfacetype,
        nodeinterface.dtype                 AS dtype
    FROM
             nodeinterface
        INNER JOIN nodeboard   nb ON nb.nodeboardid = nodeinterface.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
        LEFT JOIN site ON site.siteid = ne_view.siteid
        LEFT JOIN zone        z ON z.zone_id = site.zone_id
        LEFT JOIN boardtype ON boardtype.boardtypeid = nb.boardtypecode
    UNION
    
    --- logical node interface
    SELECT
        ne_view.node_id                     AS node_id,
        NULL                                AS nodeboardid,
        NULL                                AS boardtypecode,
        nodeinterface.nodeinterfaceid       AS id,
        nodeinterface.ipdataid              AS ipdataid,
        nodeinterface.interfacename         AS node_index,
        ne_view.objectid                    AS node_object_id,
        ne_view.versionid,
        ne_view.name                        AS node_name,
        ne_view.node_type                   AS node_type,
        site.objectid                       AS site_id,
        z.name                              AS zone_name,
        nodeinterface.serial                AS serial_number,
        nodeinterface.realportname          AS realportname,
        nodeinterface.realportname          AS port_caption,
        nodeinterface.interfacetype         AS model_identifier,
        - 1                                 AS cabinetindex,
        - 1                                 AS slotindex,
        nodeinterface.interfaceindex        AS interfaceindex,
        nodeinterface.interfacename         AS interfacename,
        to_char(nodeinterface.vlanid)       AS vlanid,
        to_char(nodeinterface.cvlanid)      AS cvlanid,
        to_char(nodeinterface.vlansettrunk) AS vlansettrunk,
        nodeinterface.sfpdescription        AS sfpdescription,
        ''                                  AS caption,
        - 1                                 AS shelfindex,
        nodeinterface.interfacetype         AS interfacetype,
        nodeinterface.dtype                 AS dtype
    FROM
             nodeinterface
        INNER JOIN ne_view ON ne_view.node_id = nodeinterface.nodeid
        LEFT JOIN site ON site.siteid = ne_view.siteid
        LEFT JOIN zone z ON z.zone_id = site.zone_id
    WHERE
        nodeinterface.nodeid IS NOT NULL;