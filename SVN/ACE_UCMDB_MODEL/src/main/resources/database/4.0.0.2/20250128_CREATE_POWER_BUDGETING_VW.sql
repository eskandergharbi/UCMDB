CREATE OR REPLACE VIEW ucmdb_power_budgeting_vw AS
    SELECT
        r.routerid  AS node_id,
        r.objectid  AS objectid,
        r.name      AS name,
        'Router'    AS node_type,
        r.versionid AS versionid,
        r.totalpower,
        r.powerthreshold,
        (
            SELECT
                SUM(nb.powerconsumption)
            FROM
                     nodeboard nb
                INNER JOIN nodeslot s ON s.slotid = nb.slotid
            WHERE
                s.nodeid = r.routerid
        )           AS totalpowerused
    FROM
        router r
    UNION
    SELECT
        es.ethernetswitchid AS node_id,
        es.objectid         AS objectid,
        es.name             AS name,
        'EthernetSwitch'    AS node_type,
        es.versionid        AS versionid,
        es.totalpower,
        es.powerthreshold,
        (
            SELECT
                SUM(nb.powerconsumption)
            FROM
                     nodeboard nb
                INNER JOIN nodeslot s ON s.slotid = nb.slotid
            WHERE
                s.nodeid = es.ethernetswitchid
        )                   AS totalpowerused
    FROM
        ethernetswitch es;