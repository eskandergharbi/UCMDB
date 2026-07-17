 CREATE OR REPLACE  VIEW UCMDB_GNODEB_TYPE_VW AS 
  SELECT
       	type.gnodebtypeid AS type_id,
     
        type.name      AS type_name,
        type.model     AS type_model,
        type.roletype_container AS role_type_container,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
           FROM
        gnodebtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        