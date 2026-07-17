  CREATE OR REPLACE  VIEW UCMDB_HSS_TYPE_VW  AS 
  SELECT
       	type.hsstypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.transmissionStandard,
        type.maxNbSubscribers,
        type.model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
    FROM
        hsstype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
      