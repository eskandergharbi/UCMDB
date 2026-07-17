CREATE OR REPLACE VIEW UCMDB_SERVICE_TYPE_CONFIGURATION_VW AS
    SELECT
        stc.*,
        (
            SELECT
                LISTAGG(sc.category, ', ') WITHIN GROUP(
                ORDER BY
                    sc.category
                )
            FROM
                sla_configuration sc
            WHERE
                sc.id IN (
                    SELECT
                        regexp_substr(stc.sla_configuration_ids, '[^,]+', 1, level)
                    FROM
                        dual
                    CONNECT BY
                        level <= regexp_count(stc.sla_configuration_ids, ',') + 1
                )
        ) AS sla_configuration_categries
    FROM
        service_type_configuration stc;