
  CREATE OR REPLACE VIEW UCMDB_TRAU_TYPE_VW AS 
  SELECT
       	type.trautypeid as type_id,
        type.name      AS type_name,
        type.trau_type_model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype
    FROM
        trautype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.trau_type_model = eqmodel.modelname;
        
        