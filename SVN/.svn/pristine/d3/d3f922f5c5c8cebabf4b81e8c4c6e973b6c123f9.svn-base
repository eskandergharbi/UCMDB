 CREATE OR REPLACE  VIEW UCMDB_ODFTYPE_VW AS 
  SELECT
       	type.OdfTypeid as type_id,
        type.name      AS type_name,
        null     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        null AS eq_model_family,
        type.category as category,
        type.defaultboardtype as defaultboardtype
    FROM
        OdfType        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;
        