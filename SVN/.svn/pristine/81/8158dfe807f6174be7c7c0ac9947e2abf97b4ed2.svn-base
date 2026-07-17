  CREATE OR REPLACE VIEW UCMDB_MFS_TYPE_VW AS 
  SELECT
       	type.mfstypeid as type_id,
        type.name      AS type_name,
        NULL     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        NULL AS eq_model_family,
        type.defaultboardtype as defaultboardtype
    FROM
        mfstype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;
        
    