CREATE OR REPLACE VIEW ucmdb_iprange_vw AS
    SELECT
        ip_range.*,
        site.name as site_name,
        zone.name as zone_name
    FROM
             iprange ip_range
        INNER JOIN site site ON ip_range.siteid = site.siteid
        INNER JOIN zone zone ON ip_range.zone_id = zone.zone_id;