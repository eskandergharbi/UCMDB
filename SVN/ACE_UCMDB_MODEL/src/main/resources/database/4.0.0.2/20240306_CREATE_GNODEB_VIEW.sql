CREATE OR REPLACE VIEW ucmdb_gnodeb_vw AS
    SELECT
        gnodeb.*,
        s.name     AS site_name,
        s.objectid AS site_object_id,
        s.latitude,
        s.longitude,
        op.name    AS operator_name,
        type.name  AS type_name,
        nep.name   AS net_status_name,
        ''         AS type_model
    FROM
        gnodeb
        LEFT JOIN site       s ON s.siteid = gnodeb.siteid
        LEFT JOIN operator   op ON op.operatorid = gnodeb.operatorid
        INNER JOIN gnodebtype type ON gnodeb.gnodebtypeid = type.gnodebtypeid
        LEFT JOIN nepstatus  nep ON nep.id = gnodeb.net_status;
    
   CREATE OR REPLACE VIEW ucmdb_gnodeb_type_vw AS 

 SELECT
       	type.gnodebtypeid AS type_id,
     
        type.name      AS type_name,
        type.model     AS type_model,
        type.roletype_container AS role_type_container,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
     
    FROM
        gnodebtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;