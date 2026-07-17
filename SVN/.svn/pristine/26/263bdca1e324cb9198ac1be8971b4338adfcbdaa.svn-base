CREATE OR REPLACE VIEW ucmdb_locationarea_vw AS
    SELECT
        la.*,
        status.name AS status_name
    FROM
        locationarea la
        LEFT JOIN nepstatus    status ON la.net_status = status.id;

 CREATE OR REPLACE VIEW ucmdb_trackingarea_vw AS
    SELECT
        *
    FROM
        trackingarea;