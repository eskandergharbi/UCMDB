CREATE OR REPLACE VIEW BTS_VW AS
SELECT
    bts.btsid,
    bts.name,
    bts.versionid,
    bts.btstypeid,
    bts.siteid,
    bts.provisioneddate,
    bts.bscid,
    bts.operatorid,
    bts.objectid,
    bts.subnetstatus,
    bts.net_status,
    bts.insertdate,
    bts.changedate,
    bts.insertedby,
    bts.changedby,
    bts.external_code,
    bts.role_container,
    bts.dtype,
    bts.dynamicAbisSupported,
    COALESCE(bts.maxNbTrx, type.maxNbTrx) AS maxNbTrx,
    COALESCE(bts.maxNbCells, type.maxNbCells) AS maxNbCells,
    COALESCE(bts.maxNbTrx4eachCell,type.maxNbTrx4eachCell) AS maxNbTrx4eachCell,
    COALESCE(bts.maxNbAssignedPdch,type.maxNbAssignedPdch) AS maxNbAssignedPdch,
    COALESCE(bts.maxNbAssignedPdchUplink, type.maxNbAssignedPdchUplink) AS maxNbAssignedPdchUplink,
    COALESCE(bts.maxNbAssignedPdchPerCellUplink, type.maxNbAssignedPdchPerCellUplink) AS maxNbAssignedPdchPerCellUplink,
    COALESCE(bts.maxNbErlangs, type.maxNbErlangs) AS maxNbErlangs,
    COALESCE(bts.maxNbErlangs4eachCell, type.maxNbErlangs4eachCell) AS maxNbErlangs4eachCell,
    COALESCE(bts.maxGprsDLTrput, type.maxGprsDLTrput) AS maxGprsDLTrput,
    COALESCE(bts.maxGprsDLTrput4eachCell,type.maxGprsDLTrput4eachCell) AS maxGprsDLTrput4eachCell,
    COALESCE(bts.maxULThroughput, type.maxULThroughput) AS maxULThroughput,
    COALESCE(bts.maxULThroughput4eachCell, type.maxULThroughput4eachCell) AS maxULThroughput4eachCell,
    COALESCE(bts.nbPcmChanPerTrx, type.nbPcmChanPerTrx) AS nbPcmChanPerTrx,
    COALESCE(bts.nbPcmChan4Bts, type.nbPcmChan4Bts) AS nbPcmChan4Bts,
    COALESCE(bts.maxNbOutgoingPorts, type.maxNbOutgoingPorts) AS maxNbOutgoingPorts,
    COALESCE(bts.MaxnbAssignedPdch4eachCell, type.MaxnbAssignedPdch4eachCell) AS maxNbAssignedPdch4eachCellDownlink,
    
    s.siteid AS site_id,
    s.name AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name AS type_name,
    type.model as type_model,
    manuf.name as manufactuer_name,
    nep.name AS status_name,
    bsc.name AS bsc_name,
    bsc.objectid AS bsc_objectid,
    op.name AS operator_name,
    eqModel.family AS eq_model_family
FROM
    bts
    LEFT JOIN site s ON s.siteid = bts.siteid
    LEFT JOIN btstype type ON bts.btstypeid = type.btstypeid
    LEFT JOIN Manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN NepStatus nep ON nep.id = bts.Net_Status
    LEFT JOIN bsc ON bsc.bscid = bts.bscid
    LEFT JOIN OPERATOR op ON bts.operatorid = op.operatorid
    LEFT JOIN EquipmentModel eqModel on type.model = eqModel.modelname;
