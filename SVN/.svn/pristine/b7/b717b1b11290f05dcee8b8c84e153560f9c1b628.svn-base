CREATE OR REPLACE VIEW ucmdb_fourgcell_vw AS
    SELECT
        cell.*,
        ltecell.tacid,
        ltecell.enodebid AS enodebid,
        ltecell.mimoconfiguration,
        ltecell.downlinkearfcn,
        ltecell.cellduplexingmode
    FROM
             cell cell
        INNER JOIN ltecell ltecell ON cell.cellid = ltecell.cellid;