CREATE OR REPLACE  VIEW UCMDB_GGSN_TYPE_VW  AS 
  SELECT
       	type.ggsntypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.maxnbthroughput as MaxNbThroughput,
        type.defaultboardtype as defaultboardtype
    FROM
        ggsntype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        