CREATE OR REPLACE VIEW ucmdb_osp_pathway_vw AS
    SELECT
        op.*,
        opt.name    AS op_type,
        opt.countofinnerducts,
        nep.name    AS net_status_name,
        s1.objectid AS site_objectid1,
        s2.objectid AS site_objectid2,
        s1.name     AS site_name1,
        s2.name     AS site_name2,
        (
            SELECT
                LISTAGG('('
                        || point.x
                        || ';'
                        || point.y
                        || ')', '') WITHIN GROUP(
                ORDER BY
                    point.x
                )
            FROM
                osppathwaypoints point
            WHERE
                point.osppathwayid = op.id
        )           AS coordinates
    FROM
        osppathway     op
        LEFT JOIN osppathwaytype opt ON opt.id = op.osppathwaytypeid
        LEFT JOIN nepstatus      nep ON nep.id = op.net_status
        LEFT JOIN site           s1 ON s1.siteid = op.site1id
        LEFT JOIN site           s2 ON s2.siteid = op.site2id;