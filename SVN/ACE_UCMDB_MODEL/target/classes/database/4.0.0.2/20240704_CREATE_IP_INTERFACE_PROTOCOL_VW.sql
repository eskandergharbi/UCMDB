CREATE OR REPLACE VIEW ucmdb_ipinterfaceprotocol_vw AS
    SELECT
        iip.ipinterfaceprotocolid,
        iip.processid,
        iip.cost,
        iip.timerhello,
        iip.timerholdingmultiplier,
        iip.timerldpcost,
        iip.circuittype,
        iip.isislevel,
        iip.nepinterfaceid,
        iip.vlanid,
        iip.hsrpgroup,
        iip.hsrppriority,
        iip.parentinterfaceid,
        iip.versionid,
        iip.insertdate,
        iip.changedate,
        iip.dtype,
        iip.ospftype,
        iip.ospfmode,
        iip.ospftexttype,
        iip.ospfkeyid,
        iip.ospfkeychainname,
        iip.ospfcost,
        iip.ospfidpsync,
        iip.ospftimerldpsync,
        iip.ospftimerhello,
        iip.ospftimerdead,
        ne_view.name      AS node_name,
        ne_view.objectid  AS node_object_id,
        ne_view.node_type AS node_type,
        ne_view.site_name AS site_name
    FROM
             ipinterfaceprotocol iip
        INNER JOIN nodeinterface ni ON ni.nodeinterfaceid = iip.nepinterfaceid
                                       AND ni.nodeid IS NULL
        INNER JOIN nodeboard     nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet   cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view       ne_view ON ne_view.node_id = cab.nodeid
                                      AND ni.nodeid IS NOT NULL
    WHERE
        iip.parentinterfaceid IS NULL
    UNION
    SELECT
        iip.ipinterfaceprotocolid,
        iip.processid,
        iip.cost,
        iip.timerhello,
        iip.timerholdingmultiplier,
        iip.timerldpcost,
        iip.circuittype,
        iip.isislevel,
        iip.nepinterfaceid,
        iip.vlanid,
        iip.hsrpgroup,
        iip.hsrppriority,
        iip.parentinterfaceid,
        iip.versionid,
        iip.insertdate,
        iip.changedate,
        iip.dtype,
        iip.ospftype,
        iip.ospfmode,
        iip.ospftexttype,
        iip.ospfkeyid,
        iip.ospfkeychainname,
        iip.ospfcost,
        iip.ospfidpsync,
        iip.ospftimerldpsync,
        iip.ospftimerhello,
        iip.ospftimerdead,
        ne_view.name      AS node_name,
        ne_view.objectid  AS node_object_id,
        ne_view.node_type AS node_type,
        ne_view.site_name AS site_name
    FROM
             ipinterfaceprotocol iip
        INNER JOIN nodeinterface ni ON ni.nodeinterfaceid = iip.nepinterfaceid
                                       AND ni.nodeid IS NOT NULL
        INNER JOIN ne_view       ne_view ON ne_view.node_id = ni.nodeid
                                      AND ni.nodeid IS NOT NULL
    WHERE
        iip.parentinterfaceid IS NULL
    UNION
    SELECT
        iip.ipinterfaceprotocolid,
        iip.processid,
        iip.cost,
        iip.timerhello,
        iip.timerholdingmultiplier,
        iip.timerldpcost,
        iip.circuittype,
        iip.isislevel,
        iip.nepinterfaceid,
        iip.vlanid,
        iip.hsrpgroup,
        iip.hsrppriority,
        iip.parentinterfaceid,
        iip.versionid,
        iip.insertdate,
        iip.changedate,
        iip.dtype,
        iip.ospftype,
        iip.ospfmode,
        iip.ospftexttype,
        iip.ospfkeyid,
        iip.ospfkeychainname,
        iip.ospfcost,
        iip.ospfidpsync,
        iip.ospftimerldpsync,
        iip.ospftimerhello,
        iip.ospftimerdead,
        ne_view.name      AS node_name,
        ne_view.objectid  AS node_object_id,
        ne_view.node_type AS node_type,
        ne_view.site_name AS site_name
    FROM
             ipinterfaceprotocol iip
        INNER JOIN nodeinterface ni ON ni.nodeinterfaceid = iip.parentinterfaceid
        INNER JOIN subinterface  si ON si.nodeinterfaceid = ni.nodeinterfaceid
        INNER JOIN nodeboard     nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet   cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view       ne_view ON ne_view.node_id = cab.nodeid
    WHERE
        iip.parentinterfaceid IS NOT NULL
        AND si.subinterfaceid = iip.nepinterfaceid
    UNION
    SELECT
        iip.ipinterfaceprotocolid,
        iip.processid,
        iip.cost,
        iip.timerhello,
        iip.timerholdingmultiplier,
        iip.timerldpcost,
        iip.circuittype,
        iip.isislevel,
        iip.nepinterfaceid,
        iip.vlanid,
        iip.hsrpgroup,
        iip.hsrppriority,
        iip.parentinterfaceid,
        iip.versionid,
        iip.insertdate,
        iip.changedate,
        iip.dtype,
        iip.ospftype,
        iip.ospfmode,
        iip.ospftexttype,
        iip.ospfkeyid,
        iip.ospfkeychainname,
        iip.ospfcost,
        iip.ospfidpsync,
        iip.ospftimerldpsync,
        iip.ospftimerhello,
        iip.ospftimerdead,
        ne_view.name      AS node_name,
        ne_view.objectid  AS node_object_id,
        ne_view.node_type AS node_type,
        ne_view.site_name AS site_name
    FROM
             ipinterfaceprotocol iip
        INNER JOIN nodeinterface ni ON ni.nodeinterfaceid = iip.parentinterfaceid
        INNER JOIN subinterface  si ON si.nodeinterfaceid = ni.nodeinterfaceid
        INNER JOIN ne_view       ne_view ON ne_view.node_id = ni.nodeid
                                      AND ni.nodeid IS NOT NULL
    WHERE
        iip.parentinterfaceid IS NOT NULL
        AND si.subinterfaceid = iip.nepinterfaceid;