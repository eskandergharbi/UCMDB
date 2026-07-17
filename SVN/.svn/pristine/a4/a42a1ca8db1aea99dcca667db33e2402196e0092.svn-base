CREATE OR REPLACE VIEW bts_type_vw AS
   
	SELECT 
       	type.btstypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.defaultBoardType as defaultBoardType,
        type.roletype_container AS role_type_container,
        type.maxNbTrx,
        type.maxNbTrx4eachCell,
        type.maxGprsDLTrput,
        type.maxGprsDLTrput4eachCell,
        type.maxULThroughput,
        type.maxULThroughput4eachCell,
        type.maxNbAssignedPdchUplink,
        type.maxNbAssignedPdchPerCellUplink,
        type.nbPcmChanPerTrx,
        type.fraAbisLoadThreshold,
        type.maxNbErlangs,
        type.maxNbErlangs4eachCell,
        type.maxNbAssignedPdch,
        type.nbPcmChan4Bts,
        type.maxNbOutgoingPorts,
        type.maxNbCells,
        type.MaxnbAssignedPdch4eachCell AS maxNbAssignedPdch4eachCellDownlink,
        manuf.manufacturerid AS manufacturerid,
        manuf.name     AS manufacturer_name,
        eqmodel.family AS eq_model_family,
        type.dtype
       
    FROM
        btstype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;