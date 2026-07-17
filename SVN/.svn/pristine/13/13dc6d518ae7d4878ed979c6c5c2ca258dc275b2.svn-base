CREATE OR REPLACE VIEW ucmdb_circuit_traffic_vw AS
   SELECT
        c.trafficsourceid,
        c.name,
        c.description,
        c.requester,
        c.vlan,
        c.versionid,
        c.traffictype,
        c.circuitdate,
        c.actualdemandsmbps,
        c.intribdetail,
        c.outtribdetail,
        c.objectid,
        c.insertdate,
        c.changedate,
        c.protectedid,
        c.capacity,
        c.subnetstatus,
        c.external_code,
        c.net_status,
        c.insertedby,
        c.changedby,
        c.addintionalinfo     AS additionalinfo,
        c.nodeid              AS source_node_id,
        ne_src.name           AS source_node_name,
        c.destinationid       AS destination_node_id,
        ne_dest.name          AS destination_node_name,
        ni_src.interfacename  AS ininterface_name,
        ni_dest.interfacename AS outinterface_name,
        type.circuittypeid    AS circuittype_id,
        type.name             AS circuittype_name
    FROM
        circuittraffic c
        LEFT JOIN circuittype    type ON c.circuittype = type.circuittypeid
        LEFT JOIN ne_view        ne_src ON c.nodeid = ne_src.node_id
        LEFT JOIN ne_view        ne_dest ON c.destinationid = ne_dest.node_id
        LEFT JOIN nodeinterface  ni_src ON c.ininterface = ni_src.nodeinterfaceid
        LEFT JOIN nodeinterface  ni_dest ON c.outinterface = ni_dest.nodeinterfaceid
    WHERE
        c.dtype = 'CircuitTraffic';