 CREATE OR REPLACE VIEW UCMDB_SMARTEXTENSION_TYPE_VW AS 
  SELECT
       	type.SmartExtensionTYPEid as type_id,
        type.name      AS type_name,
        null     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        null AS eq_model_family,
        type.defaultboardtype
     FROM
        SmartExtensionTYPE        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;
    