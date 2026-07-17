CREATE OR REPLACE VIEW ENODEB_VW AS SELECT
    enodeb.enodebid,
    enodeb.name,
    enodeb.siteid,
    enodeb.operatorid,
    enodeb.objectid,
    enodeb.net_status,
    enodeb.enodebtypeid,
    enodeb.versionid,
    enodeb.provisioneddate,
	enodeb.subnetstatus,
	enodeb.insertdate,
	enodeb.changedate,
	enodeb.insertedby,
	enodeb.changedby,
	enodeb.external_code,
	enodeb.ipAddress,
	enodeb.vlanId,
	enodeb.eth_Vc_Mapping,
	enodeb.priorityRequirementSrate,
	enodeb.interactiveRequirementSrate,
	enodeb.beRequirementSrate,
	enodeb.transmissionArchitectureMode,
	enodeb.uplink64QAMSupported,
	enodeb.icicSupported,
	enodeb.tddSupported,
	enodeb.dtype,
	enodeb.role_container,
	enodeb.elementNodeId,
	COALESCE(enodeb.maxPowerInDownlink,type.maxPowerInDownlink) AS maxPowerInDownlink,
	COALESCE(enodeb.downlinkPeakThroughput,type.downlinkPeakThroughput) AS downlinkPeakThroughput,
	COALESCE(enodeb.maxNbUsersSupported,type.maxNbUsersSupp) AS maxNbUsersSupported,
	COALESCE(enodeb.uplinkPeakThroughput,type.uplinkPeakThroughput) AS uplinkPeakThroughput,
	COALESCE(enodeb.maxNbOutgoingsPorts,type.maxNbOutgoingPorts) AS maxNbOutgoingsPorts,
	COALESCE(enodeb.maxNbCells,type.maxNbCells) AS maxNbCells,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    op.name    AS operator_name,
    nep.name AS net_status_name,
    type.model as type_model,
    manufacturer.name as MANUFACTUER_NAME
     
FROM
    enodeb
    INNER JOIN site         s ON s.siteid = enodeb.siteid
    INNER JOIN enodebtype      type ON enodeb.enodebtypeid = type.enodebtypeid
    LEFT JOIN manufacturer   ON type.manufacturerid = manufacturer.manufacturerid
    LEFT JOIN operator     op ON op.operatorid = enodeb.operatorid
    LEFT JOIN NepStatus    nep ON nep.id = enodeb.net_status;
   