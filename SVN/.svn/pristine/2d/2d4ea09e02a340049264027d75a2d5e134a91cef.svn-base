
 CREATE OR REPLACE VIEW ucmdb_xdsl_splitter_type_vw AS
    SELECT
       	type.id  as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        xdsl_splitter_type        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        