 CREATE OR REPLACE VIEW ucmdb_ont_vw AS
    SELECT
        ont.*,
        s.objectid AS site_objectid,
        s.name     AS site_name,
        otype.name AS type_name,
        otype.category,
        nep.name   AS net_status_name,
        s.latitude,
        s.longitude
    FROM
        ont
        LEFT JOIN site      s ON s.siteid = ont.siteid
        LEFT JOIN onttype   otype ON otype.onttypeid = ont.ont_type_id
        LEFT JOIN nepstatus nep ON nep.id = ont.net_status;