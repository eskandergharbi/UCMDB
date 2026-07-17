CREATE OR REPLACE VIEW ucmdb_nep_kqi_trouble_ticket_vw AS
    SELECT
        kqi_tt.*,
        nepkqi.domain             AS nepkqi_domain,
        nepkqi.name               AS nepkqi_name,
        nepkqi.operational_status AS nepkqi_operational_status,
        nepkqi.kqi_type           AS nepkqi_kqi_type,
        nepkqi.open_ticket        AS nepkqi_open_ticket,
        nepkqi.kqi_level          AS nepkqi_kqi_level,
        nepkqi.assignment_team    AS nepkqi_assignment_team,
        nepkqi.buisness_rule_desc AS nepkqi_buisness_rule_desc,
        nepkqi.insertedby         AS nepkqi_insertedby,
        nepkqi.insertdate         AS nepkqi_insertdate,
        nepkqi.changedate         AS nepkqi_changedate,
        nepkqi.changedby          AS nepkqi_changedby
    FROM
        nep_kqi_trouble_ticket kqi_tt
        LEFT JOIN nep_kqi                nepkqi ON kqi_tt.kqi_ticket_details = nepkqi.id;