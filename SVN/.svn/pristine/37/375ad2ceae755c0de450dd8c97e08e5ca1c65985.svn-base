 CREATE OR REPLACE VIEW ucmdb_router_type_vw AS
    SELECT
       	type.routertypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.category as type_category
    FROM
        routertype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
        
CREATE OR REPLACE VIEW ucmdb_supportedprotocol_vw AS
    SELECT
        *
    FROM
        supportedprotocol;