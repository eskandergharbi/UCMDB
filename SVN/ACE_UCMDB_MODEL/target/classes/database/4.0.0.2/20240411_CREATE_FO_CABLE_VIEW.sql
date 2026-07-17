CREATE OR REPLACE VIEW ucmdb_fo_cable_vw AS
    SELECT
        fc.*,
        (
            SELECT
                LISTAGG(name, ',') WITHIN GROUP(
                ORDER BY
                    name
                )
            FROM
                     focabletoosppathwaymapping fcpm
                INNER JOIN osppathway osp ON osp.id = fcpm.osppathwayid
            WHERE
                fcpm.focableid = fc.id
        )        AS osppathway_name,
        (
            SELECT
                LISTAGG(osppathwayid, ',') WITHIN GROUP(
                ORDER BY
                    osppathwayid
                )
            FROM
                focabletoosppathwaymapping fcpm
            WHERE
                fcpm.focableid = fc.id
        )        AS osppathwayid,
        fct.name AS focable_type_name,
        nep.name AS net_status_name
    FROM
        focable     fc
        LEFT JOIN focabletype fct ON fct.id = fc.focabletypeid
        LEFT JOIN nepstatus   nep ON nep.id = fc.net_status;