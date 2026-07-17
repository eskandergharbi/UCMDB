CREATE OR REPLACE VIEW ucmdb_mdfmagazine_vw AS
    SELECT
        m.*,
        c.name    AS cabinet_name,
        mdf.mdfid AS nodeid
    FROM
             mdfmagazine m
        INNER JOIN mdfcabinet c ON c.cabinetid = m.cabinetid
        INNER JOIN mdf        mdf ON mdf.mdfid = c.mdfid;