 CREATE OR REPLACE VIEW ENODEB_TYPE_VW AS 
 SELECT
       	type.enodebtypeid AS type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.roletype_container AS role_type_container,
        type.maxNbCells,
        type.maxNbOutgoingPorts,
        type.maxNbUsersSupp,
        type.uplinkPeakThroughput,
        type.downlinkPeakThroughput,
        type.maxPowerInDownlink,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.dtype,
        type.tddsupported,
        type.uplink64qamsupported,
        type.icicsupported,
        type.defaultboardtype as defaultboardtype
    FROM
        enodebtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;