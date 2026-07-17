CREATE OR REPLACE VIEW ucmdb_signal_flow_vw AS
    SELECT
        ni1.port_caption  AS port_1_caption,
        ni1.node_index    AS port_1_key,
        ni1.boardtypecode AS board_1_model,
        ni2.port_caption  AS port_2_caption,
        ni2.node_index    AS port_2_key,
        ni2.boardtypecode AS board_2_model,
        wdm.name          AS node_name,
        wdm.objectid      AS node_objectid,
        wdm.site_name     AS site_name,
        wdm.manufacturer_name,
        sf.*
    FROM
             signal_flow sf
        INNER JOIN wdm_vw        wdm ON wdm.wdmid = sf.nodeid
        LEFT JOIN ucmdb_port_vw ni1 ON sf.interface1id = ni1.id
        LEFT JOIN ucmdb_port_vw ni2 ON sf.interface2id = ni2.id;