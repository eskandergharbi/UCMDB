CREATE OR REPLACE VIEW UCMDB_MGW_TYPE_VW  AS 
  SELECT
       	type.mgwtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.mgwbhca,
        type.maxnberlangs,
        type.simcallsmgw,
        type.defaultboardtype as defaultboardtype
    FROM
        mgwtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        