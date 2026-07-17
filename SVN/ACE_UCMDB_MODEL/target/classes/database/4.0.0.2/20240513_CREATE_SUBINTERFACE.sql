CREATE OR REPLACE VIEW ucmdb_subinterface_vw AS
    SELECT DISTINCT
        si.subinterfaceid,
        si.nodeinterfaceid,
        si.name as name,
        to_char(si.cvlanid)   AS cvlanid,
        si.subinterfaceindex  AS subinterfaceindex,
        si.vlanid             AS vlanid,
        si.encapsulation_type AS encapsulation_type,
        si.timeslot           AS timeslot,
        si.physicaladdress    AS physicaladdress,
        CASE si.adminstatus
            WHEN 1 THEN
                'Shutdown'
            ELSE
                'NO Shutdown'
        END                   AS adminstatus,
        si.ipdataid           AS ipdataid,
        ip.ipaddress          AS ipaddress,
        ip.mask               AS mask,
        ipv6.ipaddress        AS v6_ipaddress,
        ipv6.ipaddress        AS linklocal,
        ipv6.prefix           AS prefix,
        ipv6.description      AS description,
        ni.interfacename      AS interfacename,
        ne_v.objectid         AS node_objectid,
        ne_v.versionid        AS versionid,
        ne_v.name             AS ne_name,
        ne_v.type_name        AS netype,
        ne_v.node_type        AS node_type,
        ne_v.node_id          AS node_id
    FROM
             subinterface si
        INNER JOIN nodeinterface ni ON si.nodeinterfaceid = ni.nodeinterfaceid
                                       AND ni.nodeid IS NOT NULL
        INNER JOIN ne_view       ne_v ON ne_v.node_id = ni.nodeid
        LEFT JOIN ipdata        ip ON si.ipdataid = ip.ipdataid
        LEFT JOIN ip_data_v6    ipv6 ON si.ipdataid = ipv6.ipdataid
    UNION ALL
    SELECT DISTINCT
        si.subinterfaceid,
        si.nodeinterfaceid,
        si.name as name,
        to_char(si.cvlanid)   AS cvlanid,
        si.subinterfaceindex  AS subinterfaceindex,
        si.vlanid             AS vlanid,
        si.encapsulation_type AS encapsulation_type,
        si.timeslot           AS timeslot,
        si.physicaladdress    AS physicaladdress,
        CASE si.adminstatus
            WHEN 1 THEN
                'Shutdown'
            ELSE
                'NO Shutdown'
        END                   AS adminstatus,
        si.ipdataid           AS ipdataid,
        ip.ipaddress          AS ipaddress,
        ip.mask               AS mask,
        ipv6.ipaddress        AS v6_ipaddress,
        ipv6.ipaddress        AS linklocal,
        ipv6.prefix           AS prefix,
        ipv6.description      AS description,
        ni.interfacename      AS interfacename,
        ne_v.objectid         AS node_objectid,
        ne_v.versionid        AS versionid,
        ne_v.name             AS ne_name,
        ne_v.type_name           AS netype,
        ne_v.node_type        AS node_type,
        ne_v.node_id          AS node_id
    FROM
             subinterface si
        INNER JOIN nodeinterface ni ON si.nodeinterfaceid = ni.nodeinterfaceid
                                       AND ni.nodeid IS NULL
        INNER JOIN nodeboard     nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet   cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view       ne_v ON ne_v.node_id = cab.nodeid
        LEFT JOIN ipdata        ip ON si.ipdataid = ip.ipdataid
        LEFT JOIN ip_data_v6    ipv6 ON si.ipdataid = ipv6.ipdataid;