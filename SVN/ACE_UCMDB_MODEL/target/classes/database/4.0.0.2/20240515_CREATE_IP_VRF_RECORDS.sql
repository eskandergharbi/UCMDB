CREATE OR REPLACE VIEW ucmdb_ip_vrf_records_vw AS 
SELECT

	rtr.nodeid,
	MAX(rtr.metric) AS metric,
	MAX(rtr.age) AS age,
	MAX(rtr.description) AS description,
	MAX(rtr.status) AS status,
	MAX(rtr.versionid) AS versionid,
	MAX(rtr.srcinterface) AS srcinterface,
	MAX(rtr.routingprotocoltype) AS routingprotocoltype,
	MAX(rtr.destip) AS destip,
	MAX(rtr.destmask) AS destmask,
	MAX(rtr.nexthopip) AS nexthopip,
	MAX(router.name) AS router_name,
	MAX(vpn.name) AS vpn_name,
	MAX(vpn.rd) AS rd,
	MAX(ni.interfacename) AS interfacename,
	MAX(ni.dtype) AS dtype,
	MAX(ne_v.name) AS node_name,
	MAX(ipd.ipaddress) AS ipaddress


FROM routingtablerecord rtr
LEFT JOIN ne_view ne_v ON rtr.nodeid = ne_v.node_id
LEFT JOIN router ON ne_v.siteid = router.siteid
LEFT JOIN vpn ON rtr.vpnid = vpn.vpnid
LEFT JOIN nodeinterface ni ON ne_v.node_id = ni.nodeid
LEFT JOIN ipdata ipd ON rtr.nodeid = ipd.nodeid

GROUP BY 
    rtr.nodeid;