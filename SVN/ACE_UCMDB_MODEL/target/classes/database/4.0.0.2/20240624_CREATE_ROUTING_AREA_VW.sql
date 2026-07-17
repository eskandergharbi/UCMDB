CREATE OR REPLACE VIEW ucmdb_routingarea_vw AS
    SELECT
        ra.*,
        status.name AS status_name
    FROM
        routingarea ra
        LEFT JOIN nepstatus   status ON ra.net_status = status.id;