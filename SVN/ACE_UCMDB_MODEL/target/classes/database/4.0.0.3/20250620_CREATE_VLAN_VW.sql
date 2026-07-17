CREATE OR REPLACE FORCE EDITIONABLE VIEW "DEV_OMANTEL"."UCMDB_VLAN_VW" ("ID", "NODE_ID", "OBJECTID", "NAME", "NODE_TYPE", "VLANLEVEL", "SUBINTERFACEINDEX", "ENCAPSULATIONTYPE", "SVLAN", "CVLAN", "DUMP_DESCRIPTION", "IPADDRESS", "MASK", "VERSIONID", "SITE_OBJECTID") AS 
  SELECT DISTINCT
        ne_view.node_type
        || ne_view.name
        || ni.interfacename
        || ni.vlanid          AS id,
        ne_view.node_id       AS node_id,
        ne_view.objectid,
        ne_view.name,
        ne_view.node_type,
        ni.interfacename      AS vlanlevel,
        to_char(si.subinterfaceindex)  AS subinterfaceindex,
        si.encapsulation_type AS encapsulationtype,
        ni.vlanid             AS svlan,
        NULL                  AS cvlan,
        ni.description        AS dump_description,
        ip.ipaddress,
        ip.mask,
        ne_view.versionid,
        ne_view.site_objectid
    FROM
             nodeinterface ni
        INNER JOIN vlan         vlan ON TO_CHAR(vlan.vlantag) = ni.vlanid
                                AND ni.vlanid IS NOT NULL
        INNER JOIN subinterface si ON ni.nodeinterfaceid = si.nodeinterfaceid
        INNER JOIN nodeboard    nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet  cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
        LEFT JOIN ipdata       ip ON ip.ipdataid = ni.ipdataid
    WHERE
            ni.dtype = 'NodeInterface'
        AND vlan.versionid = ne_view.versionid
    UNION
    SELECT DISTINCT
        ne_view.node_type
        || ne_view.name
        || ni.interfacename
        || ni.vlanid          AS id,
        ne_view.node_id       AS node_id,
        ne_view.objectid,
        ne_view.name,
        ne_view.node_type,
        ni.interfacename      AS vlanlevel,
        to_char(si.subinterfaceindex)  AS subinterfaceindex,
        si.encapsulation_type AS encapsulationtype,
        ni.vlanid             AS svlan,
        NULL                  AS cvlan,
        ni.description        AS dump_description,
        ip.ipaddress,
        ip.mask,
        ne_view.versionid,
        ne_view.site_objectid
    FROM
             nodeinterface ni
        INNER JOIN vlan         vlan ON TO_CHAR(vlan.vlantag) = ni.vlanid
                                AND ni.vlanid IS NOT NULL
        INNER JOIN subinterface si ON ni.nodeinterfaceid = si.nodeinterfaceid
        INNER JOIN ne_view ON ne_view.node_id = ni.nodeid
        LEFT JOIN ipdata       ip ON ip.ipdataid = ni.ipdataid
    WHERE
        ni.nodeid IS NOT NULL
        AND vlan.versionid = ne_view.versionid
    UNION
    SELECT DISTINCT
        ne_view.node_type
        || ne_view.name
        || ni.interfacename
        || ni.vlanid     AS id,
        ne_view.node_id  AS node_id,
        ne_view.objectid,
        ne_view.name,
        ne_view.node_type,
        ni.interfacename AS vlanlevel,
        NULL             AS subinterfaceindex,
        NULL             AS encapsulationtype,
        ni.vlanid        AS svlan,
        NULL             AS cvlan,
        ni.description   AS dump_description,
        ip.ipaddress,
        ip.mask,
        ne_view.versionid,
        ne_view.site_objectid
    FROM
             nodeinterface ni
        INNER JOIN serviceinstanceinterface si ON ni.nodeinterfaceid = si.nodeinterfaceid
        INNER JOIN vlan                     vlan ON TO_CHAR(vlan.vlantag) = ni.vlanid
                                AND ni.vlanid IS NOT NULL
        INNER JOIN nodeboard                nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet              cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
        LEFT JOIN ipdata                   ip ON ip.ipdataid = ni.ipdataid
    WHERE
            ni.dtype = 'NodeInterface'
        AND vlan.versionid = ne_view.versionid
    UNION
    SELECT DISTINCT
        ne_view.node_type
        || ne_view.name
        || ni.interfacename
        || ni.vlanid          AS id,
        ne_view.node_id       AS node_id,
        ne_view.objectid,
        ne_view.name,
        ne_view.node_type,
        ni.interfacename      AS vlanlevel,
        to_char(si.subinterfaceindex)  AS subinterfaceindex,
        si.encapsulation_type AS encapsulationtype,
        ni.vlanid             AS svlan,
        NULL                  AS cvlan,
        ni.description        AS dump_description,
        ip.ipaddress,
        ip.mask,
        ne_view.versionid,
        ne_view.site_objectid
    FROM
             nodeinterface ni
        INNER JOIN vlan         vlan ON TO_CHAR(vlan.vlantag) = ni.vlanid
                                AND ni.vlanid IS NOT NULL
        LEFT JOIN subinterface si ON ni.nodeinterfaceid = si.nodeinterfaceid
        INNER JOIN ne_view ON ne_view.node_id = ni.nodeid
        LEFT JOIN ipdata       ip ON ip.ipdataid = ni.ipdataid
    WHERE
        ni.nodeid IS NOT NULL
        AND vlan.versionid = ne_view.versionid;