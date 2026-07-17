  CREATE OR REPLACE  VIEW UCMDB_PGW_TYPE_VW AS 
  SELECT
       	type.pgwtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.transmissionstandard,
        type.maxNbThroughput,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
    FROM
        pgwtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        