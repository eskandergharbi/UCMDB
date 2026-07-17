CREATE OR REPLACE VIEW ucmdb_coax_cable_vw AS
    SELECT
        coaxc.*,
        coax_type.name AS coax_type_name,
        (
            SELECT
                LISTAGG(name, ',') WITHIN GROUP(
                ORDER BY
                    name
                )
            FROM
                     coax_cable_osp_pathway_mapping cmapping
                INNER JOIN osppathway osp ON osp.id = cmapping.osppathway_id
            WHERE
                cmapping.cable_id = coaxc.id
        )              AS name_osppathway,
       (
            SELECT
                LISTAGG(osppathway_id, ',') WITHIN GROUP(
                ORDER BY
                    osppathway_id
                )
            FROM
                coax_cable_osp_pathway_mapping cmapping
            WHERE
                cmapping.cable_id = coaxc.id
        )        AS osppathwayid,
        nep.name AS net_status_name
    FROM
        coax_cable      coaxc
        LEFT JOIN coax_cable_type coax_type ON coax_type.coax_cable_type_id = coaxc.coax_cable_type_id
        LEFT JOIN nepstatus       nep ON nep.id = coaxc.net_status;