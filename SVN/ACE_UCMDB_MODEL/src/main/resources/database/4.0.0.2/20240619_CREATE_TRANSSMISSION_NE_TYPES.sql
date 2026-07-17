CREATE OR REPLACE VIEW ucmdb_dxx_type_vw AS
    SELECT
       	type.dxxtypeid as type_id,
        type.name      AS type_name,
        model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
     FROM
        dxxtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
  
        
       
 CREATE OR REPLACE VIEW ucmdb_atmswitchtype_vw AS
    SELECT
       	type.atmswitchtypeid as type_id,
        type.name      AS type_name,
        model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
     FROM
        atmswitchtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
    

 CREATE OR REPLACE VIEW ucmdb_SmartExtension_TYPE_vw AS
    SELECT
       	type.SmartExtensionTYPEid as type_id,
        type.name      AS type_name,
        null     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        null AS eq_model_family
     FROM
        SmartExtensionTYPE        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid ;
        
 