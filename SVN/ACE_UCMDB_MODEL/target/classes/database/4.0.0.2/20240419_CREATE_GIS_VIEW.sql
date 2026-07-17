CREATE OR REPLACE VIEW ucmdb_gis_vw AS
    SELECT
        rnc.name AS dn_name,
        rnc.versionid,
        site.longitude,
        site.latitude,
        site.name,
        site.address,
        z.name   AS zone_name
    FROM
        rnc  rnc
        LEFT JOIN site site ON rnc.siteid = site.siteid
        LEFT JOIN zone z ON z.zone_id = site.zone_id
    UNION
    SELECT
        nvl(info.value, '') AS dn_name,
        idu.versionid,
        site.longitude,
        site.latitude,
        site.name,
        site.address,
        z.name              AS zone_name
    FROM
        idu                   idu
        LEFT JOIN site                  site ON idu.siteid = site.siteid
         LEFT JOIN zone z ON z.zone_id = site.zone_id
        LEFT JOIN elementadditionalinfo info ON idu.iduid = info.elementid
                                                AND info.attribute = 'DN Name'
    UNION
    SELECT
        nodeb.name AS dn_name,
        nodeb.versionid,
        site.longitude,
        site.latitude,
        site.name,
        site.address,
        z.name     AS zone_name
    FROM
        nodeb nodeb
        LEFT JOIN site  site ON nodeb.siteid = site.siteid
        LEFT JOIN zone  z ON z.zone_id = site.zone_id
    UNION
    SELECT
        bts.name AS dn_name,
        bts.versionid,
        site.longitude,
        site.latitude,
        site.name,
        site.address,
        z.name   AS zone_name
    FROM
        bts  bts
        LEFT JOIN site site ON bts.siteid = site.siteid
        LEFT JOIN zone z ON z.zone_id = site.zone_id
    UNION
    SELECT
        'PLMN-PLMN/ZTE2G-1/ZBSC-'
        || bsc.name
        || '/ZSITE-'
        || site.objectid AS dn_name,
        bsc.versionid,
        site.longitude,
        site.latitude,
        site.name,
        site.address,
        z.name           AS zone_name
    FROM
        bsc  bsc
        LEFT JOIN site site ON bsc.siteid = site.siteid
        LEFT JOIN zone z ON z.zone_id = site.zone_id
    UNION
    SELECT
    CASE
        WHEN REGEXP_LIKE(site.objectid, '^\d+$') THEN 'PLMN-PLMN/ZTELTE-1/ZENUB-'|| TO_CHAR(TO_NUMBER(site.objectid) + 7000)
        ELSE 'PLMN-PLMN/ZTELTE-1/ZENUB-' || site.objectid
    END AS dn_name,
        enodeb.versionid,
        site.longitude,
        site.latitude,
        site.name,
        site.address,
        z.name      AS zone_name
    FROM
        enodeb enodeb
        LEFT JOIN site   site ON enodeb.siteid = site.siteid
        LEFT JOIN zone   z ON z.zone_id = site.zone_id;