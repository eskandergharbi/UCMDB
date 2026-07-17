CREATE OR REPLACE VIEW ucmdb_neighborrecord_vw AS
    SELECT
        neighbor_record.*,
        ne_view.name AS neighbor_name
    FROM
        neighborrecord neighbor_record
        LEFT JOIN ne_view        ne_view ON neighbor_record.farnodeid = ne_view.node_id;