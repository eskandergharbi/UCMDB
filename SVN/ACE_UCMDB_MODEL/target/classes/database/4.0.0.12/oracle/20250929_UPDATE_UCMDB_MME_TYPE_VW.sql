
  CREATE OR REPLACE VIEW UCMDB_MME_TYPE_VW AS 
  SELECT
       	type.mmetypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.maxNbCells,
		type.maxNbErlangs,
		type.maxNbeNodeBs,
		type.transmissionStandard,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
    FROM
        mmetype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        