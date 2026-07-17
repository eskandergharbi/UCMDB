CREATE OR REPLACE VIEW ucmdb_gsmcell_vw AS
    SELECT
        cell.*,
        gs.racid,
        gs.lacid,
        gs.btsid as bts_id
    FROM
             cell cell
        INNER JOIN gsmcell gs ON cell.cellid = gs.cellid;

CREATE OR REPLACE VIEW ucmdb_threegcell_vw AS
    SELECT
        cell.*,
        threegc.racid,
        threegc.lacid,
        threegc.nodebid AS nodebid
    FROM
             cell cell
        INNER JOIN threegcell threegc ON cell.cellid = threegc.cellid;