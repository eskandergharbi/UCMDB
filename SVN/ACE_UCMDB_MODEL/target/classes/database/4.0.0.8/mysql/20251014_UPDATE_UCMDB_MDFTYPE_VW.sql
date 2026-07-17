 CREATE OR REPLACE  VIEW UCMDB_MDFTYPE_VW AS 
  SELECT
       	type.MdfTypeid as type_id,
        type.name      AS type_name,
        null     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        null AS eq_model_family,
        category as category,
        type.defaultboardtype as defaultboardtype,
        type.AUTO_CREATE_BSW
    FROM
        MdfType        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;