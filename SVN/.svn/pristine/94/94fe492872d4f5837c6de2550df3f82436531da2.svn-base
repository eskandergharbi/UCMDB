CREATE OR REPLACE VIEW ucmdb_lambdaservice_vw AS
    SELECT
        ls.*,
        src_node.name        AS start_node_name,
        end_node.name        AS end_node_name,
        src_node.site_name   AS start_site_name,
        end_node.site_name   AS end_site_name,
        ni1.interfacetype AS service_type,
        'Sh'
        || regexp_substr(replace(ni1.node_index, '/', '-'),
                         '^[^-]+-(.*)$',
                         1,
                         1,
                         NULL,
                         1)             AS in_client,
        'Sh'
        || regexp_substr(replace(ni2.node_index, '/', '-'),
                         '^[^-]+-(.*)$',
                         1,
                         1,
                         NULL,
                         1)             AS out_client,
        board1.board_caption AS board_1_caption,
        board2.board_caption AS board_2_caption
    FROM
        lambdaservice       ls
        LEFT JOIN ne_view             src_node ON src_node.node_id = ls.startnodeid
        LEFT JOIN ne_view             end_node ON end_node.node_id = ls.endnodeid
        LEFT JOIN ucmdb_port_vw       ni1 ON ls.startnodeid = ni1.node_id
                                       AND ni1.node_index = ls.startinterface
        LEFT JOIN ucmdb_port_vw       ni2 ON ls.endnodeid = ni2.node_id
                                       AND ni2.node_index = ls.endinterface
        LEFT JOIN ucmdb_node_board_vw board1 ON board1.id = ni1.nodeboardid
        LEFT JOIN ucmdb_node_board_vw board2 ON board2.id = ni2.nodeboardid;