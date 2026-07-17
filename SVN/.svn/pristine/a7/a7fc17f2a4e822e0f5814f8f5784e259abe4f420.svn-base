CREATE OR REPLACE VIEW ucmdb_mdftype_vw AS
    SELECT
       	type.mdftypeid as type_id,
        type.name      AS type_name,
        null     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        null AS eq_model_family,
        category as category
    FROM
        mdftype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;
        