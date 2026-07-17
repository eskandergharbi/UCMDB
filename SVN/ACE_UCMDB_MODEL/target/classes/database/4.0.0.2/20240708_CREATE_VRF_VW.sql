CREATE OR REPLACE VIEW ucmdb_vrf_vw AS
    SELECT
        vpn.vpnid,
        vpn.name,
        vpn.identifier,
        vpn.technology,
        vpn.vrfstatus,
        vpn.owner,
        vpn.assignedby,
        vpn.insertdate,
        vpn.rd,
        vpn.rtimport,
        vpn.rtexport,
        vpn.type,
        vpn.description,
        vpn.versionid,
        ne.objectid,
        ne.node_type AS ne_type,
        zone.name    AS zone_name,
        CASE
            WHEN ni.port_caption IS NULL THEN
                ni.node_index
            ELSE
                ni.port_caption
        END          AS vrf_level,
        ip.ipaddress AS ip_address,
        ip.mask      AS mask,
        ni.vlanid    AS vlanid
    FROM
             vpn vpn
        INNER JOIN ipinterfaceprotocol iip ON iip.vpnid = vpn.vpnid
        LEFT JOIN ucmdb_port_vw       ni ON ni.id = iip.parentinterfaceid
                                      AND ni.node_id IS NOT NULL
        INNER JOIN ip_ne_view          ne ON ne.node_id = ni.node_id
        LEFT JOIN zone                zone ON vpn.zone = zone.zone_id
        LEFT JOIN ipdata              ip ON ip.ipdataid = ni.ipdataid
    WHERE
        vpn.vrfstatus = 'UsedByNetwork'
    UNION
    SELECT
        vpn.vpnid,
        vpn.name,
        vpn.identifier,
        vpn.technology,
        vpn.vrfstatus,
        vpn.owner,
        vpn.assignedby,
        vpn.insertdate,
        vpn.rd,
        vpn.rtimport,
        vpn.rtexport,
        vpn.type,
        vpn.description,
        vpn.versionid,
        ne.objectid,
        ne.node_type AS ne_type,
        zone.name    AS zone_name,
        CASE
            WHEN ni.port_caption IS NULL THEN
                ni.node_index
            ELSE
                ni.port_caption
        END          AS vrf_level,
        ip.ipaddress AS ip_address,
        ip.mask      AS mask,
        ni.vlanid    AS vlanid
    FROM
             vpn vpn
        INNER JOIN ipinterfaceprotocol iip ON iip.vpnid = vpn.vpnid
        LEFT JOIN ucmdb_port_vw       ni ON ni.id = iip.parentinterfaceid
                                      AND ni.node_id IS NULL
        INNER JOIN nodeboard           nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet         cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ip_ne_view          ne ON ne.node_id = cab.nodeid
        LEFT JOIN zone                zone ON vpn.zone = zone.zone_id
        LEFT JOIN ipdata              ip ON ip.ipdataid = ni.ipdataid
    WHERE
        vpn.vrfstatus = 'UsedByNetwork'
    UNION
    SELECT
        vpn.vpnid,
        vpn.name,
        vpn.identifier,
        vpn.technology,
        vpn.vrfstatus,
        vpn.owner,
        vpn.assignedby,
        vpn.insertdate,
        vpn.rd,
        vpn.rtimport,
        vpn.rtexport,
        vpn.type,
        vpn.description,
        vpn.versionid,
        ne.objectid  AS node_object_id,
        ne.node_type AS ne_type,
        zone.name    AS zone_name,
        NULL         AS vrf_level,
        NULL         AS ip_address,
        NULL         AS mask,
        NULL         AS vlanid
    FROM
             vpn vpn
        INNER JOIN rsvp       rsvp ON rsvp.vpnid = vpn.vpnid
        INNER JOIN ip_ne_view ne ON ne.node_id = rsvp.routerid
        LEFT JOIN zone       zone ON vpn.zone = zone.zone_id;