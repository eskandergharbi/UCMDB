CREATE OR REPLACE VIEW ucmdb_ran_interface AS
    SELECT
        ran.*,
        part1.participant_id AS participant1_id,
        part1.instanceid     AS node1_id,
        part1.nodetype       AS node1_type,
        ne_vw1.name          AS node1_name,
        part2.participant_id AS participant2_id,
        part2.instanceid     AS node2_id,
        part2.nodetype       AS node2_type,
        ne_vw2.name          AS node2_name,
        status.name          AS status_name
    FROM
        ranlogicalinterface     ran
        LEFT JOIN nepstatus status ON ran.net_status = status.id
        LEFT JOIN (
            SELECT
                rli.interface_id,
                MAX(CASE WHEN part1.participant_id IS NOT NULL THEN part1.participant_id END) AS participantid1,
                MIN(CASE WHEN part1.participant_id <> part2.participant_id THEN part2.participant_id ELSE NULL END) AS participantid2
            FROM
                ranlogicalinterface     rli
                LEFT JOIN raninterfaceparticipant part1 ON rli.interface_id = part1.interface_id
                LEFT JOIN raninterfaceparticipant part2 ON rli.interface_id = part2.interface_id
            GROUP BY
                rli.interface_id
        )                       inter_ran ON ran.interface_id = inter_ran.interface_id
        LEFT JOIN raninterfaceparticipant part1 ON inter_ran.participantid1 = part1.participant_id
        LEFT JOIN raninterfaceparticipant part2 ON inter_ran.participantid2 = part2.participant_id
        LEFT JOIN ne_view                 ne_vw1 ON part1.instanceid = ne_vw1.node_id
        LEFT JOIN ne_view                 ne_vw2 ON part2.instanceid = ne_vw2.node_id
    ORDER BY
        ran.interface_id;
