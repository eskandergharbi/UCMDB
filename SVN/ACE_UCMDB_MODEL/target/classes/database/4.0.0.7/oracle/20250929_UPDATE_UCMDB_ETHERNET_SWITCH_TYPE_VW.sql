		  CREATE OR REPLACE VIEW UCMDB_ETHERNET_SWITCH_TYPE_VW AS 
  SELECT
       	type.ethernetswitchtypeid as type_id,
        type.name      AS type_name,
        type.switchmodel     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
    FROM
        ethernetswitchtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.switchmodel = eqmodel.modelname;
		