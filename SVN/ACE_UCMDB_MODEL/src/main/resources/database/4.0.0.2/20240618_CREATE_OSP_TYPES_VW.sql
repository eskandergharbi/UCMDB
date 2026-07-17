 CREATE OR REPLACE VIEW ucmdb_ont_type_vw AS
    SELECT
       	type.onttypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        onttype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_optical_splitter_type_vw AS
    SELECT
       	type.id as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        optical_splitter_type        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
            
        
 CREATE OR REPLACE VIEW ucmdb_xdsl_box_type_vw AS
    SELECT
       	type.id as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        xdsl_box_type        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
    
        
 CREATE OR REPLACE VIEW ucmdb_odftype_vw AS
    SELECT
       	type.odftypeid as type_id,
        type.name      AS type_name,
        null     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        null AS eq_model_family,
        type.category as category
    FROM
        odftype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid ;
