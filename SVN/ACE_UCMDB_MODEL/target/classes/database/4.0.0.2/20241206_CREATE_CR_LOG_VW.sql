CREATE OR REPLACE VIEW ucmdb_cr_log_vw AS
    SELECT
        cr.*
    FROM
        cr_log cr;