  CREATE OR REPLACE  VIEW UCMDB_WDM_TYPE_VW AS 
  SELECT
       	type.wdmtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.AGGREGATIONCAPABILITY as AGGREGATIONCAPABILITY,
        type.defaultboardtype
    FROM
        wdmtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        