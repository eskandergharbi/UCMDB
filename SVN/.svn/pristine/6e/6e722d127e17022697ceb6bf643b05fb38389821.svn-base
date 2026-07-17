CREATE OR REPLACE VIEW ucmdb_routemap_vw AS
    SELECT
        omap.*,
        (
            SELECT
                LISTAGG(ippl.name, ',') WITHIN GROUP(
                ORDER BY
                    ippl.name
                )
            FROM
                     ipprefixlist ippl
                INNER JOIN routemapipprefix ip_pref ON ippl.ipprefixlistid = ip_pref.ipprefixlistid
            WHERE
                ip_pref.routemapid = omap.routemapid
        ) AS ip_pref_list_names,
        (
            SELECT
                LISTAGG(al.identifier, ',') WITHIN GROUP(
                ORDER BY
                    al.identifier
                )
            FROM
                     accesslist al
                INNER JOIN routemapaccesslist rmal ON al.accesslistid = rmal.accesslistid
            WHERE
                rmal.routemapid = omap.routemapid
        ) AS access_list_identifiers
    FROM
        routemap         omap
        LEFT JOIN routemapipprefix ip_prefix ON omap.routemapid = ip_prefix.routemapid;