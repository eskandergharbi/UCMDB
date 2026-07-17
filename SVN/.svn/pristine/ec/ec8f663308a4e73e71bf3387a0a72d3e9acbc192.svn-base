CREATE OR REPLACE VIEW NODEB_VW AS SELECT DISTINCT
    nodeb.nodebid,
    nodeb.siteid,
    nodeb.name,
    nodeb.versionid,
    nodeb.objectid,
    nodeb.nodebtypeid,
    nodeb.totalIubTrputStd,
    nodeb.totalIubTrputMin,
    nodeb.totalIubTrPut100,
	nodeb.totalIubTrPut95,
	nodeb.totalIubTrPut98,
	nodeb.totalIubTrPutAvg,
	nodeb.trafficKbpsAverage,
	nodeb.csIubTrPut100,
	nodeb.csIubTrPut95,
	nodeb.csIubTrPut98,
	nodeb.csIubTrPutAvg,
	nodeb.csIubTrPutMin,
	nodeb.csIubTrPutStd,
	nodeb.hsdPaIubTrPut100,
	nodeb.hsdPaIubTrPut95,
	nodeb.hsdPaIubTrPut98,
	nodeb.iUbOverHeadFactor,
	nodeb.loadFactor4Dimensioning,
	nodeb.loadFactor4OverloadedAlarms,
	nodeb.maxHsdPatrPut100,
	nodeb.maxHsdPatrPut95,
	nodeb.maxHsdPatrPut98,
	nodeb.eth_Vc_Mapping,
	nodeb.role_container,
	nodeb.realTimeActualDemandsMbps,
	nodeb.provisioneddate,
	nodeb.subnetstatus,
	nodeb.net_status,
	nodeb.insertdate,
	nodeb.changedate,
	nodeb.insertedby,
	nodeb.changedby,
	nodeb.external_code,
	nodeb.interactiveActualDemandsMbps,
	nodeb.hsdpaIubTrputKbps,
	nodeb.priorityActualDemandsMbps,
	nodeb.bestEffortActualDemandsMbps,
	nodeb.rncid,
	nodeb.maxDltrPut,
	nodeb.oldRnc,
	
	CASE 
        WHEN nodeb.availableCesPerCellInul IS NOT NULL AND nodeb.availableCesPerCellInul <> '' THEN CAST(nodeb.availableCesPerCellInul AS INT)
        ELSE type.availableCesPerCellInul 
    END AS availableCesPerCellInul,
    
	CASE 
        WHEN nodeb.maxPsultrPut IS NOT NULL AND nodeb.maxPsultrPut <> '' THEN CAST(nodeb.maxPsultrPut AS FLOAT)
        ELSE type.maxPsultrPut  
    END AS maxPsultrPut,
   
    CASE 
        WHEN nodeb.maxAvailableChannelDownlink IS NOT NULL AND nodeb.maxAvailableChannelDownlink <> '' THEN CAST(nodeb.maxAvailableChannelDownlink AS INT)
        ELSE type.maxAvailableChannelDownlink 
    END AS maxAvailableChannelDownlink,
    
    CASE 
        WHEN nodeb.maxAvailableChannelUplink IS NOT NULL AND nodeb.maxAvailableChannelUplink <> '' THEN CAST(nodeb.maxAvailableChannelUplink AS INT)
        ELSE type.maxAvailableChannelUplink 
    END AS maxAvailableChannelUplink,
    
    CASE 
        WHEN nodeb.maxUltrPut IS NOT NULL AND nodeb.maxUltrPut <> '' THEN CAST(nodeb.maxUltrPut AS FLOAT)
        ELSE type.maxUltrPut 
    END AS maxUltrPut,
    
    CASE 
        WHEN nodeb.maxTrPowerPerCell IS NOT NULL AND nodeb.maxTrPowerPerCell <> '' THEN CAST(nodeb.maxTrPowerPerCell AS FLOAT)
        ELSE type.maxTrPowerPerCell 
    END AS maxTrPowerPerCell,
    
	CASE 
        WHEN nodeb.maxNbCells IS NOT NULL THEN nodeb.maxNbCells
        ELSE type.maxNbCells 
    END AS maxNbCells,
    
	CASE 
        WHEN nodeb.maxNbErlangs IS NOT NULL AND nodeb.maxNbErlangs <> '' THEN CAST(nodeb.maxNbErlangs AS FLOAT)
        ELSE type.maxNbErlangs 
    END AS maxNbErlangs,
    
	CASE 
        WHEN nodeb.maxPsdltrPut IS NOT NULL AND nodeb.maxPsdltrPut <> '' THEN CAST(nodeb.maxPsdltrPut AS FLOAT)
        ELSE type.maxPsdltrPut 
    END AS maxPsdltrPut,
    CASE 
        WHEN nodeb.maxCsultrPut IS NOT NULL AND nodeb.maxCsultrPut <> '' THEN CAST(nodeb.maxCsultrPut AS FLOAT)
        ELSE type.maxCsultrPut 
    END AS maxCsultrPut,
    
    CASE 
        WHEN nodeb.maxNbPsUsersSupp IS NOT NULL AND nodeb.maxNbPsUsersSupp <> '' THEN CAST(nodeb.maxNbPsUsersSupp AS INT)
        ELSE type.maxNbPsUsersSupp  
    END AS maxNbPsUsersSupp,
    
    CASE 
        WHEN nodeb.maxNbCsUsersSupp IS NOT NULL AND nodeb.maxNbCsUsersSupp <> '' THEN CAST(nodeb.maxNbCsUsersSupp AS INT)
        ELSE type.maxNbCsUsersSupp 
    END AS maxNbCsUsersSupp,

    CASE 
        WHEN  nodeb.maxCsdltrPut IS NOT NULL AND nodeb.maxCsdltrPut <> '' THEN CAST(nodeb.maxCsdltrPut AS FLOAT)
        ELSE type.maxCsdltrPut 
    END AS maxCsdltrPut,
    
    CASE 
        WHEN nodeb.availableCesPerCellinDL IS NOT NULL AND nodeb.availableCesPerCellinDL <> '' THEN CAST(nodeb.availableCesPerCellinDL AS INT)
        ELSE type.availableCesPerCellinDL 
    END AS availableCesPerCellinDL,
    
    CASE 
        WHEN nodeb.maxRtwpPerCell IS NOT NULL AND nodeb.maxRtwpPerCell <> '' THEN CAST(nodeb.maxRtwpPerCell AS INT)
        ELSE type.maxRtwpPerCell
    END AS maxRtwpPerCell,
   
     CASE 
        WHEN nodeb.maxTrPower IS NOT NULL AND nodeb.maxTrPower <> '' THEN CAST(nodeb.maxTrPower AS FLOAT)
        ELSE type.maxTrPower 
    END AS maxTrPower,
    

	nodeb.elementNodeId,
	nodeb.dtype,
	nodeb.csIubTrputKbps,
	nodeb.controlActualDemandsMbps,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
      type.model as type_model,
    op.name    AS operator_name,
    nep.name AS net_status_name,
    rnc.name AS rnc_name,
    rnc.objectid AS rnc_objectid,
    null AS JVCO,
    tgc.mimoenabled,
    tgc.supportshspda,
    tgc.hsupaenabled,
    tgc.qam64enabled,
    null AS oam_ip
    
FROM
    nodeb
    
    LEFT JOIN site s ON s.siteid = nodeb.siteid
    LEFT JOIN nodebtype type ON nodeb.nodebtypeid = type.nodebtypeid
    LEFT JOIN operator op ON op.operatorid = nodeb.operatorid
    LEFT JOIN NepStatus nep ON nep.id = nodeb.net_status
    LEFT JOIN rnc ON rnc.rncid = nodeb.rncid
    LEFT JOIN threegcell tgc ON nodeb.nodebid = tgc.nodebid;
