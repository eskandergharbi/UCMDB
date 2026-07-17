CREATE OR REPLACE FUNCTION split_tr_link_id(TR_LINK_ID VARCHAR2) 
RETURN NUMBER IS
    v_array SYS.ODCIVARCHAR2LIST;
BEGIN
    
    SELECT REGEXP_SUBSTR(TR_LINK_ID, '[^:]+', 1, LEVEL) 
    BULK COLLECT INTO v_array
    FROM DUAL
    CONNECT BY REGEXP_SUBSTR(TR_LINK_ID, '[^:]+', 1, LEVEL) IS NOT NULL;
    
    RETURN v_array.COUNT;
END;
/


CREATE OR REPLACE FUNCTION nodeBoardIsConnected(
    pBoardId VARCHAR2,
    pTypeNode VARCHAR2,
    pInterfaceType VARCHAR2,
    pIsConnected VARCHAR2
) RETURN NUMBER IS
    v_count NUMBER := 0;
    v_total_count NUMBER := 0;
BEGIN
    IF UPPER(pIsConnected) = 'TRUE' THEN
        SELECT COUNT(*)
        INTO v_count
        FROM nodeinterface ni
        JOIN ne_view ne ON ne.node_id = ni.nodeid
        WHERE ni.nodeid = pBoardId
          AND ne.node_type = pTypeNode 
          AND ni.InterfaceType = pInterfaceType
          AND split_tr_link_id(ni.TR_LINK_ID) > 0;
    ELSE
        SELECT COUNT(*)
        INTO v_count
        FROM nodeinterface ni
        JOIN ne_view ne ON ne.node_id = ni.nodeid
        WHERE ni.nodeid = pBoardId
          AND ne.node_type = pTypeNode
          AND ni.InterfaceType = pInterfaceType
          AND split_tr_link_id(ni.TR_LINK_ID) = 0;
    END IF;
    v_total_count := v_total_count + v_count;
  
    v_count := 0;

    IF UPPER(pIsConnected) = 'TRUE' THEN
        SELECT COUNT(*)
        INTO v_count
        FROM nodeinterface ni
        INNER JOIN nodeboard nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ns ON ns.slotid = nb.slotid
        INNER JOIN nodeshelf nsh ON nsh.shelfid = ns.shelfid
        INNER JOIN nodecabinet cab ON cab.cabinetid = nsh.cabinetid
        INNER JOIN ne_view ne ON ne.node_id = cab.nodeid
        WHERE ne.node_id = pBoardId
          AND ne.node_type = pTypeNode
          AND ni.InterfaceType = pInterfaceType
          AND split_tr_link_id(ni.TR_LINK_ID) > 0;
    ELSE
        SELECT COUNT(*)
        INTO v_count
        FROM nodeinterface ni
        INNER JOIN nodeboard nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ns ON ns.slotid = nb.slotid
        INNER JOIN nodeshelf nsh ON nsh.shelfid = ns.shelfid
        INNER JOIN nodecabinet cab ON cab.cabinetid = nsh.cabinetid
        INNER JOIN ne_view ne ON ne.node_id = cab.nodeid
        WHERE ne.node_id = pBoardId
          AND ne.node_type = pTypeNode
          AND ni.InterfaceType = pInterfaceType
          AND split_tr_link_id(ni.TR_LINK_ID) = 0;
    END IF;
    v_total_count := v_total_count + v_count;

    RETURN v_total_count;
END;
/

CREATE OR REPLACE VIEW ucmdb_board_occupancy_vw AS
    SELECT
    
    ne_view.model,
    ne_view.name,
    ne_view.netype,
    ne_view.node_id,
    ne_view.node_type,
  	hsite.objectid AS hub_site_object_id,
    site.objectid AS site_id,
    ne_view.versionid,
    zone.name AS zone_name,
    ne_view.objectid,
    nb.model AS model_nodeboard,
    bt.boardtypecode,
    ni.interfacename,
    ni.interfacetype,
    nb.BOARDINDEXONSLOT,
    to_char(ni.tr_link_id) AS tr_link_id,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GETH', 'TRUE') AS GETHUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GETH', 'FALSE') AS GETHFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GETH', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GETH', 'FALSE') AS GETHTotalCount,
    0.0 AS GETHUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDME', 'TRUE') AS WDMEvenBandUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDME', 'FALSE') AS WDMEvenBandFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDME', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDME', 'FALSE') AS WDMEvenBandTotalCount,
    0.0 AS WDMEUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ISDN', 'TRUE') AS ISDNUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ISDN', 'FALSE') AS ISDNFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ISDN', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ISDN', 'FALSE') AS ISDNTotalCount,
    0.0 AS ISDNUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OpticalConnector', 'TRUE') AS OpticalConnectorUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OpticalConnector', 'FALSE') AS OpticalConnectorFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OpticalConnector', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OpticalConnector', 'FALSE') AS OpticalConnectorTotalCount,
    0.0 AS OpticalConnectorUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ONT', 'TRUE') AS ONTUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ONT', 'FALSE') AS ONTFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ONT', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ONT', 'FALSE') AS ONTTotalCount,
    0.0 AS ONTUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM64', 'TRUE') AS STM64UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM64', 'FALSE') AS ASSTM64FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM64', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM64', 'FALSE') AS STM64TotalCount,
    0.0 AS STM64UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'TENGETH', 'TRUE') AS TENGETHUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'TENGETH', 'FALSE') AS TENGETHFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'TENGETH', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'TENGETH', 'FALSE') AS TENGETHTotalCount,
    0.0 AS TENGETHUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'IF', 'TRUE') AS IFUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'IF', 'FALSE') AS IFFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'IF', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'IF', 'FALSE') AS IFTotalCount,
    0.0 AS IFUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line', 'TRUE') AS LineUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line', 'FALSE') AS LineFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line', 'FALSE') AS LineTotalCount,
    0.0 AS LineUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Protection_Line', 'TRUE') AS ProtectionLineUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Protection_Line', 'FALSE') AS ProtectionLineFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Protection_Line', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Protection_Line', 'FALSE') AS ProtectionLineTotalCount,
    0.0 AS ProtectionLineUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda', 'TRUE') AS LambdaUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda', 'FALSE') AS LambdaFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda', 'FALSE') AS LambdaTotalCount,
    0.0 AS LambdaUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E3', 'TRUE') AS E3UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E3', 'FALSE') AS E3FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E3', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E3', 'FALSE') AS E3TotalCount,
    0.0 AS E3UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'HDSL', 'TRUE') AS HDSLUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'HDSL', 'FALSE') AS HDSLFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'HDSL', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'HDSL', 'FALSE') AS HDSLTotalCount,
    0.0 AS HDSLUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GPON', 'TRUE') AS GPONUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GPON', 'FALSE') AS GPONFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GPON', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'GPON', 'FALSE') AS GPONTotalCount,
    0.0 AS GPONUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_IN', 'TRUE') AS WDMINUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_IN', 'FALSE') AS WDMINFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_IN', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_IN', 'FALSE') AS WDMINTotalCount,
    0.0 AS WDMINUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM', 'TRUE') AS DCMUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM', 'FALSE') AS DCMFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM', 'FALSE') AS DCMTotalCount,
    0.0 AS DCMUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VOA', 'TRUE') AS VOAUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VOA', 'FALSE') AS VOAFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VOA', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VOA', 'FALSE') AS VOATotalCount,
    0.0 AS VOAUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL2PLUS', 'TRUE') AS ADSL2PLUSUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL2PLUS', 'FALSE') AS ADSL2PLUSFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL2PLUS', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL2PLUS', 'FALSE') AS ADSL2PLUSTotalCount,
    0.0 AS ADSL2PLUSUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2e', 'TRUE') AS OTU2eUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2e', 'FALSE') AS OTU2eFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2e', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2e', 'FALSE') AS OTU2eTotalCount,
    0.0 AS OTU2eUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM16', 'TRUE') AS STM16UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM16', 'FALSE') AS STM16FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM16', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM16', 'FALSE') AS STM16TotalCount,
    0.0 AS STM16UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_OUT', 'TRUE') AS WDMOUTUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_OUT', 'FALSE') AS WDMOUTFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_OUT', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_OUT', 'FALSE') AS WDMOUTTotalCount,
    0.0 AS WDMOUTUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_IN', 'TRUE') AS LineINUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_IN', 'FALSE') AS LineINFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_IN', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_IN', 'FALSE') AS LineINTotalCount,
    0.0 AS LineINUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'COMBO', 'TRUE') AS COMBOUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'COMBO', 'FALSE') AS COMBOFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'COMBO', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'COMBO', 'FALSE') AS COMBOTotalCount,
    0.0 AS COMBOUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_OUT', 'TRUE') AS DCMOUTUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_OUT', 'FALSE') AS DCMOUTFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_OUT', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_OUT', 'FALSE') AS DCMOUTTotalCount,
    0.0 AS DCMOUTUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_Odd_Band', 'TRUE') AS WDMOddBandUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_Odd_Band', 'FALSE') AS WDMOddBandFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_Odd_Band', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM_Odd_Band', 'FALSE') AS WDMOddBandTotalCount,
    0.0 AS WDMOddBandUsagePercentage,
   
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM4', 'TRUE') AS STM4UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM4', 'FALSE') AS STM4FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM4', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM4', 'FALSE') AS STM4TotalCount,
    0.0 AS STM4UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2', 'TRUE') AS OTU2UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2', 'FALSE') AS OTU2FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU2', 'FALSE') AS OTU2TotalCount,
    0.0 AS OTU2UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_OUT', 'TRUE') AS MONOUTUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_OUT', 'FALSE') AS MONOUTFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_OUT', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_OUT', 'FALSE') AS ASMONOUTTotalCount,
    0.0 AS ASMONOUTUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'XFP', 'TRUE') AS XFPUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'XFP', 'FALSE') AS XFPFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'XFP', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'XFP', 'FALSE') AS XFPTotalCount,
    0.0 AS XFPUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VDSL2', 'TRUE') AS VDSL2UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VDSL2', 'FALSE') AS VDSL2FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VDSL2', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'VDSL2', 'FALSE') AS VDSL2TotalCount,
    0.0 AS VDSL2UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'POTS', 'TRUE') AS POTSUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'POTS', 'FALSE') AS POTSFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'POTS', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'POTS', 'FALSE') AS POTSTotalCount,
   	0.0 AS POTSUsagePercentage,
   	
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Supervision', 'TRUE') AS SupervisionUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Supervision', 'FALSE') AS SupervisionFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Supervision', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Supervision', 'FALSE') AS SupervisionTotalCount,
    0.0 AS SupervisionUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_IN', 'TRUE') AS DCMINUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_IN', 'FALSE') AS DCMINFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_IN', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'DCM_IN', 'FALSE') AS DCMINTotalCount,
    0.0 AS DCMINUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM1', 'TRUE') AS STM1UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM1', 'FALSE') AS STM1FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM1', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'STM1', 'FALSE') AS STM1TotalCount,
    0.0 AS STM1UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ALARM', 'TRUE') AS ALARMUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ALARM', 'FALSE') AS ALARMFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ALARM', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ALARM', 'FALSE') AS ALARMTotalCount,
    0.0 AS ALARMUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_OUT', 'TRUE') AS ASLineOUTUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_OUT', 'FALSE') AS LineOUTFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_OUT', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Line_OUT', 'FALSE') AS LineOUTTotalCount,
    0.0 AS ASLineOUTUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Main_Line', 'TRUE') AS MainLineUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Main_Line', 'FALSE') AS MainLineFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Main_Line', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Main_Line', 'FALSE') AS MainLineTotalCount,
    0.0 AS MainLineUsagePercentage,
     
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL', 'TRUE') AS ADSLUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL', 'FALSE') AS ADSLFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ADSL', 'FALSE') AS ADSLTotalCount,
    0.0 AS ADSLUsagePercentage,
     
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'xDSL', 'TRUE') AS xDSLUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'xDSL', 'FALSE') AS xDSLFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'xDSL', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'xDSL', 'FALSE') AS xDSLTotalCount,
    0.0 AS xDSLUsagePercentage,
     
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'FETH', 'TRUE') AS FETHUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'FETH', 'FALSE') AS FETHFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'FETH', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'FETH', 'FALSE') AS FETHTotalCount,
    0.0 AS FETHUsagePercentage,
     
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SHDSL', 'TRUE') AS SHDSLUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SHDSL', 'FALSE') AS SHDSLFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SHDSL', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SHDSL', 'FALSE') AS SHDSLTotalCount,
     0.0 AS SHDSLUsagePercentage,
     
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E1', 'TRUE') AS E1UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E1', 'FALSE') AS E1FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E1', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'E1', 'FALSE') AS E1TotalCount,
    0.0 AS E1UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda_WDM_OSC', 'TRUE') AS LambdaWDMOSCUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda_WDM_OSC', 'FALSE') AS LambdaWDMOSCFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda_WDM_OSC', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'Lambda_WDM_OSC', 'FALSE') AS LambdaWDMOSCTotalCount,
    0.0 AS LambdaWDMOSCUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ETH', 'TRUE') AS ETHUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ETH', 'FALSE') AS ETHFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ETH', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'ETH', 'FALSE') AS ETHTotalCount,
    0.0 AS ETHUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM', 'TRUE') AS WDMUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM', 'FALSE') AS WDMFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'WDM', 'FALSE') AS WDMTotalCount,
    0.0 AS WDMUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'CPOS', 'TRUE') AS CPOSUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'CPOS', 'FALSE') AS CPOSFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'CPOS', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'CPOS', 'FALSE') AS CPOSTotalCount,
    0.0 AS CPOSUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_IN', 'TRUE') AS MONINUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_IN', 'FALSE') AS MONINFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_IN', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'MON_IN', 'FALSE') AS MONINTotalCount,
    0.0 AS MONINUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU3', 'TRUE') AS OTU3UsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU3', 'FALSE') AS OTU3FreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU3', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'OTU3', 'FALSE') AS OTU3TotalCount,
    0.0 AS OTU3UsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SFP', 'TRUE') AS SFPUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SFP', 'FALSE') AS SFPFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SFP', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'SFP', 'FALSE') AS SFPTotalCount,
    0.0 AS SFPUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'UNKNOWN', 'TRUE') AS UNKNOWNUsedPorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'UNKNOWN', 'FALSE') AS UNKNOWNFreePorts,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'UNKNOWN', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, 'UNKNOWN', 'FALSE') AS  UNKNOWNTotalCount,
    0.0 AS UNKNOWNUsagePercentage,
    
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, '_10GPON', 'TRUE') AS GPONUsedPorts10,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, '_10GPON', 'FALSE') AS GPONFreePorts10,
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, '_10GPON', 'TRUE') + 
    nodeBoardIsConnected(nb.nodeboardid, ne_view.node_type, '_10GPON', 'FALSE') AS GPONTotalCount10,
    0.0 AS GPONUsagePercentage10,
    
    
    CAB.CABINETINDEX || '_' || nsh.SHELFINDEX || '_' || ns.SLOTINDEX || '_' || nb.BOARDINDEXONSLOT AS NODE_BOARD_LOCATION
   

    
    FROM nodeboard nb
    
    LEFT JOIN nodeinterface ni ON nb.nodeboardid = ni.nodeboardid
    LEFT JOIN boardtype bt ON nb.boardtypecode = bt.boardtypeid
    LEFT JOIN nodeslot ns ON ns.slotid = nb.slotid
    LEFT JOIN nodeshelf nsh ON nsh.shelfid = ns.shelfid
    LEFT JOIN nodecabinet cab ON cab.cabinetid = nsh.cabinetid
    LEFT JOIN ne_view  ON cab.nodeid = ne_view.node_id
    LEFT JOIN site ON site.siteid = ne_view.siteid
    LEFT JOIN site          hsite ON site.parenthubsiteid = hsite.siteid
	LEFT JOIN Zone  ON Zone.zone_id = SITE.zone_id;