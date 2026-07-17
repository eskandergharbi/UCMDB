CREATE OR REPLACE VIEW ucmdb_ip_data_vw AS
-- ip data on logical interface 
    SELECT
        ip.*,
        CASE
            WHEN ni.vlanid IS NOT NULL THEN
                to_char(ni.vlanid)
            WHEN ni.vlansettrunk IS NOT NULL THEN
                to_char(vlansettrunk)
        END                AS vlanid,
        NULL               AS subinterfaceindex,
        ni.description     AS dumps_description,
        ne_v.objectid      AS node_objectid,
        ne_v.name          AS name,
        ne_v.type_name     AS netype,
        ne_v.node_type     AS node_type,
        ne_v.node_id       AS node_id,
        ne_v.typecategory  AS typecategory,
        ne_v.zone_id       AS zoneid,
        ne_v.zone_name     AS zone_name,
        ne_v.zone_objectid AS zone_objectid,
        ne_v.siteid        AS site_id,
        ne_v.site_objectid AS site_objectid,
        ne_v.site_name     AS site_name,
        ir.fromip          AS fromip,
        ir.toip            AS toip,
        ir.fromip
        || ''
        || ir.toip         AS range,
        ''                 AS vpn_name,
        ''                 AS inner_vlan,
        NULL               AS vlan,
        NULL               AS networkip,
        NULL               AS broadcastip
    FROM
             ipdata ip
        INNER JOIN nodeinterface    ni ON ip.nodeid = ni.nodeinterfaceid
        INNER JOIN light_nodes_view ne_v ON ni.nodeid = ne_v.node_id
        LEFT JOIN iprange          ir ON ip.iprangeid = ir.iprangeid
    WHERE
        ni.nodeid IS NOT NULL
    UNION
    
    -- ip data on subinterface interface related to logical interface
    SELECT
        ip.*,
        CASE
            WHEN vrf.vlanid IS NOT NULL THEN
                to_char(vrf.vlanid)
            WHEN ni.vlanid IS NOT NULL THEN
                to_char(ni.vlanid)
            WHEN ni.vlansettrunk IS NOT NULL THEN
                to_char(vlansettrunk)
        END                  AS vlanid,
        si.subinterfaceindex AS subinterfaceindex,
        ni.description       AS dumps_description,
        ne_v.objectid        AS node_objectid,
        ne_v.name            AS name,
        ne_v.type_name       AS netype,
        ne_v.node_type       AS node_type,
        ne_v.node_id         AS node_id,
        ne_v.typecategory    AS typecategory,
        ne_v.zone_id         AS zoneid,
        ne_v.zone_name       AS zone_name,
        ne_v.zone_objectid   AS zone_objectid,
        ne_v.siteid          AS site_id,
        ne_v.site_objectid   AS site_objectid,
        ne_v.site_name       AS site_name,
        ir.fromip            AS fromip,
        ir.toip              AS toip,
        ir.fromip
        || ''
        || ir.toip           AS range,
        ''                   AS vpn_name,
        ''                   AS inner_vlan,
        NULL                 AS vlan,
        NULL                 AS networkip,
        NULL                 AS broadcastip
    FROM
             ipdata ip
        INNER JOIN subinterface     si ON ip.nodeid = si.subinterfaceid
        INNER JOIN nodeinterface    ni ON si.nodeinterfaceid = ni.nodeinterfaceid
        INNER JOIN light_nodes_view ne_v ON ni.nodeid = ne_v.node_id
        LEFT JOIN iprange          ir ON ip.iprangeid = ir.iprangeid
        LEFT JOIN (
            SELECT
                iip.*,
                ROW_NUMBER()
                OVER(PARTITION BY iip.nepinterfaceid
                     ORDER BY
                         iip.nepinterfaceid
                ) AS rn
            FROM
                ipinterfaceprotocol iip
            WHERE
                    dtype = 'Vrf'
                AND vlanid IS NOT NULL
                AND vlanid <> ''
        )                vrf ON vrf.nepinterfaceid = ni.nodeinterfaceid
                 AND vrf.rn = 1
                 
                     -- ip data on subinterface interface related to physical interface
    UNION ALL
    SELECT
        ip.*,
        CASE
            WHEN vrf.vlanid IS NOT NULL THEN
                to_char(vrf.vlanid)
            WHEN ni.vlanid IS NOT NULL THEN
                to_char(ni.vlanid)
            WHEN ni.vlansettrunk IS NOT NULL THEN
                to_char(vlansettrunk)
        END                  AS vlanid,
        si.subinterfaceindex AS subinterfaceindex,
        ni.description       AS dumps_description,
        ne_v.objectid        AS node_objectid,
        ne_v.name            AS name,
        ne_v.type_name       AS netype,
        ne_v.node_type       AS node_type,
        ne_v.node_id         AS node_id,
        ne_v.typecategory    AS typecategory,
        ne_v.zone_id         AS zoneid,
        ne_v.zone_name       AS zone_name,
        ne_v.zone_objectid   AS zone_objectid,
        ne_v.siteid          AS site_id,
        ne_v.site_objectid   AS site_objectid,
        ne_v.site_name       AS site_name,
        ir.fromip            AS fromip,
        ir.toip              AS toip,
        ir.fromip
        || ''
        || ir.toip           AS range,
        ''                   AS vpn_name,
        ''                   AS inner_vlan,
        NULL                 AS vlan,
        NULL                 AS networkip,
        NULL                 AS broadcastip
    FROM
             ipdata ip
        INNER JOIN subinterface     si ON ip.nodeid = si.subinterfaceid
        INNER JOIN nodeinterface    ni ON si.nodeinterfaceid = ni.nodeinterfaceid
        INNER JOIN nodeboard        nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet      cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN light_nodes_view ne_v ON ne_v.node_id = cab.nodeid
        LEFT JOIN iprange          ir ON ip.iprangeid = ir.iprangeid
        LEFT JOIN (
            SELECT
                iip.*,
                ROW_NUMBER()
                OVER(PARTITION BY iip.nepinterfaceid
                     ORDER BY
                         iip.nepinterfaceid
                ) AS rn
            FROM
                ipinterfaceprotocol iip
            WHERE
                    dtype = 'Vrf'
                AND vlanid IS NOT NULL
                AND vlanid <> ''
        )                vrf ON vrf.nepinterfaceid = ni.nodeinterfaceid
                 AND vrf.rn = 1
    UNION
    SELECT
        ip.*,
        CASE
            WHEN vrf.vlanid IS NOT NULL THEN
                to_char(vrf.vlanid)
            WHEN ni.vlanid IS NOT NULL THEN
                to_char(ni.vlanid)
            WHEN ni.vlansettrunk IS NOT NULL THEN
                to_char(vlansettrunk)
        END                AS vlanid,
        NULL               AS subinterfaceindex,
        ni.description     AS dumps_description,
        ne_v.objectid      AS node_objectid,
        ne_v.name          AS name,
        ne_v.type_name     AS netype,
        ne_v.node_type     AS node_type,
        ne_v.node_id       AS node_id,
        ne_v.typecategory  AS typecategory,
        ne_v.zone_id       AS zoneid,
        ne_v.zone_name     AS zone_name,
        ne_v.zone_objectid AS zone_objectid,
        ne_v.siteid        AS site_id,
        ne_v.site_objectid AS site_objectid,
        ne_v.site_name     AS site_name,
        ir.fromip          AS fromip,
        ir.toip            AS toip,
        ir.fromip
        || ''
        || ir.toip         AS range,
        ''                 AS vpn_name,
        ''                 AS inner_vlan,
        NULL               AS vlan,
        NULL               AS networkip,
        NULL               AS broadcastip
    FROM
             ipdata ip
        INNER JOIN nodeinterface    ni ON ip.nodeid = ni.nodeinterfaceid
        INNER JOIN nodeboard        nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet      cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN light_nodes_view ne_v ON ne_v.node_id = cab.nodeid
        LEFT JOIN iprange          ir ON ip.iprangeid = ir.iprangeid
        LEFT JOIN (
            SELECT
                iip.*,
                ROW_NUMBER()
                OVER(PARTITION BY iip.nepinterfaceid
                     ORDER BY
                         iip.nepinterfaceid
                ) AS rn
            FROM
                ipinterfaceprotocol iip
            WHERE
                    dtype = 'Vrf'
                AND vlanid IS NOT NULL
                AND vlanid <> ''
        )                vrf ON vrf.nepinterfaceid = ni.nodeinterfaceid
                 AND vrf.rn = 1
    WHERE
        ni.nodeid IS NULL
    UNION
    SELECT
        ip.*,
        to_char(ni.vlanid) AS vlanid,
        NULL               AS subinterfaceindex,
        ni.description     AS dumps_description,
        ne_v.objectid      AS node_objectid,
        ne_v.name          AS name,
        ne_v.type_name     AS netype,
        ne_v.node_type     AS node_type,
        ne_v.node_id       AS node_id,
        ne_v.typecategory  AS typecategory,
        ne_v.zone_id       AS zoneid,
        ne_v.zone_name     AS zone_name,
        ne_v.zone_objectid AS zone_objectid,
        ne_v.siteid        AS site_id,
        ne_v.site_objectid AS site_objectid,
        ne_v.site_name     AS site_name,
        ir.fromip          AS fromip,
        ir.toip            AS toip,
        ir.fromip
        || ''
        || ir.toip         AS range,
        ''                 AS vpn_name,
        ''                 AS inner_vlan,
        NULL               AS vlan,
        NULL               AS networkip,
        NULL               AS broadcastip
    FROM
             ipdata ip
        INNER JOIN hsrp                hsrp ON ip.ipaddress = hsrp.hsrpipid
        INNER JOIN ipinterfaceprotocol hsrp_rec ON hsrp_rec.hsrpid = hsrp.hsrpid
                                                   AND hsrp_rec.dtype = 'HsrpRecord'
        LEFT JOIN nodeinterface       ni ON ip.nodeid = hsrp_rec.nepinterfaceid
        INNER JOIN light_nodes_view    ne_v ON ni.nodeid = ne_v.node_id
        LEFT JOIN iprange             ir ON ip.iprangeid = ir.iprangeid
    WHERE
        ni.nodeid IS NOT NULL
    UNION
    SELECT
        ip.*,
        to_char(ni.vlanid) AS vlanid,
        NULL               AS subinterfaceindex,
        ni.description     AS dumps_description,
        ne_v.objectid      AS node_objectid,
        ne_v.name          AS name,
        ne_v.type_name     AS netype,
        ne_v.node_type     AS node_type,
        ne_v.node_id       AS node_id,
        ne_v.typecategory  AS typecategory,
        ne_v.zone_id       AS zoneid,
        ne_v.zone_name     AS zone_name,
        ne_v.zone_objectid AS zone_objectid,
        ne_v.siteid        AS site_id,
        ne_v.site_objectid AS site_objectid,
        ne_v.site_name     AS site_name,
        ir.fromip          AS fromip,
        ir.toip            AS toip,
        ir.fromip
        || ''
        || ir.toip         AS range,
        ''                 AS vpn_name,
        ''                 AS inner_vlan,
        NULL               AS vlan,
        NULL               AS networkip,
        NULL               AS broadcastip
    FROM
             ipdata ip
        INNER JOIN hsrp                hsrp ON ip.ipaddress = hsrp.hsrpipid
        INNER JOIN ipinterfaceprotocol hsrp_rec ON hsrp_rec.hsrpid = hsrp.hsrpid
                                                   AND hsrp_rec.dtype = 'HsrpRecord'
        LEFT JOIN nodeinterface       ni ON ip.nodeid = hsrp_rec.parentinterfaceid
        INNER JOIN light_nodes_view    ne_v ON ni.nodeid = ne_v.node_id
        LEFT JOIN iprange             ir ON ip.iprangeid = ir.iprangeid
    WHERE
        ni.nodeid IS NOT NULL
    UNION
    SELECT
        ip.*,
        to_char(ni.vlansettrunk) AS vlanid,
        NULL                     AS subinterfaceindex,
        ni.description           AS dumps_description,
        ne_v.objectid            AS node_objectid,
        ne_v.name                AS name,
        ne_v.type_name           AS netype,
        ne_v.node_type           AS node_type,
        ne_v.node_id             AS node_id,
        ne_v.typecategory        AS typecategory,
        ne_v.zone_id             AS zoneid,
        ne_v.zone_name           AS zone_name,
        ne_v.zone_objectid       AS zone_objectid,
        ne_v.siteid              AS site_id,
        ne_v.site_objectid       AS site_objectid,
        ne_v.site_name           AS site_name,
        ir.fromip                AS fromip,
        ir.toip                  AS toip,
        ir.fromip
        || ''
        || ir.toip               AS range,
        ''                       AS vpn_name,
        ''                       AS inner_vlan,
        NULL                     AS vlan,
        NULL                     AS networkip,
        NULL                     AS broadcastip
    FROM
             ipdata ip
        INNER JOIN hsrp                hsrp ON ip.ipaddress = hsrp.hsrpipid
        INNER JOIN ipinterfaceprotocol hsrp_rec ON hsrp_rec.hsrpid = hsrp.hsrpid
                                                   AND hsrp_rec.dtype = 'HsrpRecord'
        LEFT JOIN nodeinterface       ni ON ip.nodeid = hsrp_rec.parentinterfaceid
        INNER JOIN nodeboard           nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet         cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN light_nodes_view    ne_v ON ne_v.node_id = cab.nodeid
        LEFT JOIN iprange             ir ON ip.iprangeid = ir.iprangeid
    WHERE
        ni.nodeid IS NULL
    UNION
    SELECT
        ip.*,
        to_char(ni.vlansettrunk) AS vlanid,
        NULL                     AS subinterfaceindex,
        ni.description           AS dumps_description,
        ne_v.objectid            AS node_objectid,
        ne_v.name                AS name,
        ne_v.type_name           AS netype,
        ne_v.node_type           AS node_type,
        ne_v.node_id             AS node_id,
        ne_v.typecategory        AS typecategory,
        ne_v.zone_id             AS zoneid,
        ne_v.zone_name           AS zone_name,
        ne_v.zone_objectid       AS zone_objectid,
        ne_v.siteid              AS site_id,
        ne_v.site_objectid       AS site_objectid,
        ne_v.site_name           AS site_name,
        ir.fromip                AS fromip,
        ir.toip                  AS toip,
        ir.fromip
        || ''
        || ir.toip               AS range,
        ''                       AS vpn_name,
        ''                       AS inner_vlan,
        NULL                     AS vlan,
        NULL                     AS networkip,
        NULL                     AS broadcastip
    FROM
             ipdata ip
        INNER JOIN hsrp                hsrp ON ip.ipaddress = hsrp.hsrpipid
        INNER JOIN ipinterfaceprotocol hsrp_rec ON hsrp_rec.hsrpid = hsrp.hsrpid
                                                   AND hsrp_rec.dtype = 'HsrpRecord'
        LEFT JOIN nodeinterface       ni ON ip.nodeid = hsrp_rec.nepinterfaceid
        INNER JOIN nodeboard           nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet         cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN light_nodes_view    ne_v ON ne_v.node_id = cab.nodeid
        LEFT JOIN iprange             ir ON ip.iprangeid = ir.iprangeid
    WHERE
        ni.nodeid IS NULL;