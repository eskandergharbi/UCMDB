CREATE OR REPLACE VIEW ucmdb_routingtablerecord_vw AS
    SELECT
        routing_record.*,
        vpn.name AS vpn_name,
        ne_view.name     AS node_name,
        ne_view.objectid AS node_object_id,
        ne_view.node_type as node_type
    FROM
        routingtablerecord routing_record
        LEFT JOIN vpn                vpn ON routing_record.vpnid = vpn.vpnid
        LEFT JOIN ne_view            ne_view ON routing_record.nodeid = ne_view.node_id;
        