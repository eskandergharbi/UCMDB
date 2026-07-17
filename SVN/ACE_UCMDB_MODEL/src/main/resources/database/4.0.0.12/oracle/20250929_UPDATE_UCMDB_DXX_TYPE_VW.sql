		  CREATE OR REPLACE  VIEW UCMDB_DXX_TYPE_VW AS 
  SELECT
       	type.dxxtypeid as type_id,
        type.name      AS type_name,
        model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
     FROM
        dxxtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
		