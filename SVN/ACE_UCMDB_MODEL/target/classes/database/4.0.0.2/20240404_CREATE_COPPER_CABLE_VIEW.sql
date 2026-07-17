CREATE OR REPLACE VIEW ucmdb_copper_cable_vw AS
    SELECT
        copper.*,
        type.name AS coppercable_type,
        (
            SELECT
                LISTAGG(name, ',') WITHIN GROUP(
                ORDER BY
                    name
                )
            FROM
                     coppercabletoosppathwaymapping cmapping
                INNER JOIN osppathway osp ON osp.id = cmapping.osppathwayid
            WHERE
                cmapping.coppercableid = copper.id
        )         AS name_osppathway,
        (
            SELECT
                LISTAGG(osppathwayid, ',') WITHIN GROUP(
                ORDER BY
                    osppathwayid
                )
            FROM
                coppercabletoosppathwaymapping cmapping
            WHERE
                cmapping.coppercableid = copper.id
        )        AS osppathwayid,
        nep.name AS net_status_name
    FROM
        coppercable     copper
        LEFT JOIN coppercabletype type ON type.id = copper.coppercabletypeid
        LEFT JOIN nepstatus   nep ON nep.id = copper.net_status;