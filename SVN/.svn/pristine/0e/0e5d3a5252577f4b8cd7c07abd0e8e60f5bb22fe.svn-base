CREATE OR REPLACE VIEW ucmdb_ethernet_switch_type_vw AS
    SELECT
       	type.ethernetswitchtypeid as type_id,
        type.name      AS type_name,
        type.switchmodel     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        ethernetswitchtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.switchmodel = eqmodel.modelname;