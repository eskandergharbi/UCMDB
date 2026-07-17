--- should be reviewed

CREATE OR REPLACE VIEW ucmdb_ip_data_v6_vw AS 
SELECT
    ip6.ipdataid,
    ip6.ipaddress AS ipaddress,
    ip6.versionid AS versionid,
    ip6.gatweway AS gateway,
    ip6.description AS description,
    ip6.ipstatus AS ipstatus,
    ip6.requester AS requester,
    ip6.assignedby AS assignedby,
    ip6.ipdate AS ipdate,
    ip6.prefix AS prefix,
    ir.fromip AS fromip,
    ir.toip AS toip,
    ir.fromip ||''|| ir.toip AS range,
    ne_v.objectid AS node_objectid,
    ne_v.name AS name,
    ne_v.type_name AS netype,
    ne_v.node_type AS node_type,
    ne_v.node_id AS node_id,
    ne_v.typecategory AS typecategory,
    ne_v.zone_name AS zone_name,
    ne_v.site_name AS site_name,
    si.subinterfaceindex AS subinterfaceindex,
    vpn.name AS vpn_name,
    
    CASE 
        WHEN si.subInterfacerole = 1 OR si.subinterfaceindex > 99999999 THEN 'Secondary'
        WHEN si.subInterfacerole != 1 AND si.subinterfaceindex <= 99999999 THEN TO_CHAR(si.subinterfaceindex)
        ELSE ''
    END AS result_subinterfaceindex,
    
    CASE 
        WHEN si.subInterfacerole = 1 OR si.subinterfaceindex > 99999999 AND ni.interfacename IS NOT NULL THEN ni.interfacename || ' Secondary'
        ELSE ni.interfacename
    END AS interfacename,
    ni.description AS dumpsdescription,
    si.subInterfacerole AS subInterfacerole,
    iip.vlanid AS vlanid
FROM ip_data_v6 ip6
INNER JOIN nodeinterface ni ON ip6.nodeid = ni.nodeid AND ni.nodeid is not null
INNER JOIN ne_view ne_v ON ne_v.node_id = ni.nodeid
LEFT JOIN subinterface si ON ni.nodeinterfaceid = si.nodeinterfaceid
LEFT JOIN ipinterfaceprotocol iip ON si.vlanid = iip.vlanid
LEFT JOIN vpn ON iip.vpnid = vpn.vpnid
LEFT JOIN iprange ir ON ip6.iprangeid = ir.iprangeid
union
SELECT
    ip6.ipdataid,
    ip6.ipaddress AS ipaddress,
    ip6.versionid AS versionid,
    ip6.gatweway AS gateway,
    ip6.description AS description,
    ip6.ipstatus AS ipstatus,
    ip6.requester AS requester,
    ip6.assignedby AS assignedby,
    ip6.ipdate AS ipdate,
    ip6.prefix AS prefix,
    ir.fromip AS fromip,
    ir.toip AS toip,
    ir.fromip ||''|| ir.toip AS range,
    ne_v.objectid AS node_objectid,
    ne_v.name AS name,
    ne_v.type_name AS netype,
    ne_v.node_type AS node_type,
    ne_v.node_id AS node_id,
    ne_v.typecategory AS typecategory,
    ne_v.zone_name AS zone_name,
    ne_v.site_name AS site_name,
    si.subinterfaceindex AS subinterfaceindex,
    vpn.name AS vpn_name,
    
    CASE 
        WHEN si.subInterfacerole = 1 OR si.subinterfaceindex > 99999999 THEN 'Secondary'
        WHEN si.subInterfacerole != 1 AND si.subinterfaceindex <= 99999999 THEN TO_CHAR(si.subinterfaceindex)
        ELSE ''
    END AS result_subinterfaceindex,
    
    CASE 
        WHEN (si.subInterfacerole) = 1 OR si.subinterfaceindex > 99999999 AND ni.interfacename IS NOT NULL THEN ni.interfacename || ' Secondary'
        ELSE ni.interfacename
    END AS interfacename,
    ni.description AS dumpsdescription,
    si.subInterfacerole AS subInterfacerole,
    iip.vlanid AS vlanid
FROM ip_data_v6 ip6
 INNER JOIN nodeinterface ni ON ip6.nodeid = ni.nodeinterfaceid
        INNER JOIN nodeboard     nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet   cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view       ne_v ON ne_v.node_id = cab.nodeid
LEFT JOIN subinterface si ON ni.nodeinterfaceid = si.nodeinterfaceid
LEFT JOIN ipinterfaceprotocol iip ON si.vlanid = iip.vlanid
LEFT JOIN vpn ON iip.vpnid = vpn.vpnid
LEFT JOIN iprange ir ON ip6.iprangeid = ir.iprangeid 
;
