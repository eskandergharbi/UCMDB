CREATE OR REPLACE VIEW UCMDB_VERTEX_TYPE_ATTRIBUTE AS
SELECT
        attribute.*,
       	role.role_name
    FROM
        attribute       attribute
        LEFT JOIN role    role ON role.role_id = attribute.role_id;