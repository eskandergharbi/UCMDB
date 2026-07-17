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

CREATE OR REPLACE FUNCTION nodeIsConnected(
    pNodeId VARCHAR2,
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
        WHERE ni.nodeid = pNodeId
          AND ne.node_type = pTypeNode 
          AND ni.InterfaceType = pInterfaceType
          AND split_tr_link_id(ni.TR_LINK_ID) > 0;
    ELSE
        SELECT COUNT(*)
        INTO v_count
        FROM nodeinterface ni
        JOIN ne_view ne ON ne.node_id = ni.nodeid
        WHERE ni.nodeid = pNodeId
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
        WHERE ne.node_id = pNodeId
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
        WHERE ne.node_id = pNodeId
          AND ne.node_type = pTypeNode
          AND ni.InterfaceType = pInterfaceType
          AND split_tr_link_id(ni.TR_LINK_ID) = 0;
    END IF;
    v_total_count := v_total_count + v_count;

    RETURN v_total_count;
END;
/


CREATE OR REPLACE VIEW ucmdb_node_interface_report_vw AS
    SELECT
        ne_view.model,
        ne_view.name,
        ne_view.netype,
        ne_view.node_id,
        ne_view.node_type,
        ni.interfacename,
        to_char(ni.tr_link_id)                                                           AS tr_link_id,
        ni.interfacetype,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E1', 'TRUE')                AS E1CONNECTED,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E1', 'FALSE')               AS NumberOfE1NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E2', 'TRUE')                AS NumberOfE2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E2', 'FALSE')               AS NumberOfE2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E3', 'TRUE')                AS NumberOfE3Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E3', 'FALSE')               AS NumberOfE3NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E4', 'TRUE')                AS NumberOfE4Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'E4', 'FALSE')               AS NumberOfE4NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM1', 'TRUE')              AS NumberOfSTM1Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM1', 'FALSE')             AS NumberOfSTM1NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM2', 'TRUE')              AS NumberOfSTM2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM2', 'FALSE')             AS NumberOfSTM2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM4', 'TRUE')              AS NumberOfSTM4Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM4', 'FALSE')             AS NumberOfSTM4NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM8', 'TRUE')              AS NumberOfSTM8Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM8', 'FALSE')             AS NumberOfSTM8NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM16', 'TRUE')             AS NumberOfSTM16Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM16', 'FALSE')            AS NumberOfSTM16NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM32', 'TRUE')             AS NumberOfSTM32Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM32', 'FALSE')            AS NumberOfSTM32NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM64', 'TRUE')             AS NumberOfSTM64Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM64', 'FALSE')            AS NumberOfSTM64NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM256', 'TRUE')            AS NumberOfSTM256Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'STM256', 'FALSE')           AS NumberOfSTM256NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ETH', 'TRUE')               AS NumberOfETHConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ETH', 'FALSE')              AS NumberOfETHNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FETH', 'TRUE')              AS NumberOfFETHConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FETH', 'FALSE')             AS NumberOfFETHNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GETH', 'TRUE')              AS NumberOfGETHConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GETH', 'FALSE')             AS NumberOfGETHNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TENGETH', 'TRUE')           AS NumberOfTENGETHConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TENGETH', 'FALSE')          AS NumberOfTENGETHNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Serial', 'TRUE')            AS NumberOfSerialConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Serial', 'FALSE')           AS NumberOfSerialNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Aux', 'TRUE')               AS NumberOfAuxConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Aux', 'FALSE')              AS NumberOfAuxNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Controller', 'TRUE')        AS NumberOfControllerConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Controller', 'FALSE')       AS NumberOfControllerNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Supervision', 'TRUE')       AS NumberOfSupervisionConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Supervision', 'FALSE')      AS NumberOfSupervisionNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SFP', 'TRUE')               AS NumberOfSFPConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SFP', 'FALSE')              AS NumberOfSFPNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SFPPLUS', 'TRUE')           AS NumberOfSFPPLUSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SFPPLUS', 'FALSE')          AS NumberOfSFPPLUSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'XFP', 'TRUE')               AS NumberOfXFPConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'XFP', 'FALSE')              AS NumberOfXFPNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OpticalConnector', 'TRUE')  AS NumberOfOpticalConnectorConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OpticalConnector', 'FALSE') AS NumberOfOpticalConnectorNotConnected
        ,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FortyGETH', 'TRUE')         AS NumberOfFortyGETHConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FortyGETH', 'FALSE')        AS NumberOfFortyGETHNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GBIC', 'TRUE')              AS NumberOfGBICConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GBIC', 'FALSE')             AS NumberOfGBICNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'XENPAK', 'TRUE')            AS NumberOfXENPAKConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'XENPAK', 'FALSE')           AS NumberOfXENPAKNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'X2', 'TRUE')                AS NumberOfX2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'X2', 'FALSE')               AS NumberOfX2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM', 'TRUE')               AS NumberOfWDMConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM', 'FALSE')              AS NumberOfWDMNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'HundredGETH', 'TRUE')       AS NumberOfHundredGETHConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'HundredGETH', 'FALSE')      AS NumberOfHundredGETHNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Line', 'TRUE')              AS NumberOfLineConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Line', 'FALSE')             AS NumberOfLineNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU1', 'TRUE')              AS NumberOfOTU1Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU1', 'FALSE')             AS NumberOfOTU1NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU2', 'TRUE')              AS NumberOfOTU2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU2', 'FALSE')             AS NumberOfOTU2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU2e', 'TRUE')             AS NumberOfOTU2eConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU2e', 'FALSE')            AS NumberOfOTU2eNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU3', 'TRUE')              AS NumberOfOTU3Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU3', 'FALSE')             AS NumberOfOTU3NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU3e2', 'TRUE')            AS NumberOfOTU3e2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU3e2', 'FALSE')           AS NumberOfOTU3e2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU4', 'TRUE')              AS NumberOfOTU4Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU4', 'FALSE')             AS NumberOfOTU4NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Lambda', 'TRUE')            AS NumberOfLambdaConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Lambda', 'FALSE')           AS NumberOfLambdaNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Thru', 'TRUE')              AS NumberOfThruConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Thru', 'FALSE')             AS NumberOfThruNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'CLS', 'TRUE')               AS NumberOfCLSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'CLS', 'FALSE')              AS NumberOfCLSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OMD', 'TRUE')               AS NumberOfOMDConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OMD', 'FALSE')              AS NumberOfOMDNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'IOM', 'TRUE')               AS NumberOfIOMConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'IOM', 'FALSE')              AS NumberOfIOMNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'EXP', 'TRUE')               AS NumberOfEXPConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'EXP', 'FALSE')              AS NumberOfEXPNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DCM', 'TRUE')               AS NumberOfDCMConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DCM', 'FALSE')              AS NumberOfDCMNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Lambda_WDM_OSC', 'TRUE')    AS NumberOfLambdaWDMOSCconnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Lambda_WDM_OSC', 'FALSE')   AS NumberOfLambdaWDMOSCNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_BAND', 'TRUE')          AS NumberOfWDMBANDConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_BAND', 'FALSE')         AS NumberOfWDMBANDNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU1', 'TRUE')              AS NumberOfODU1Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU1', 'FALSE')             AS NumberOfODU1NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU1e', 'TRUE')             AS NumberOfODU1eConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU1e', 'FALSE')            AS NumberOfODU1eNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU1f', 'TRUE')             AS NumberOfODU1fConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU1f', 'FALSE')            AS NumberOfODU1fNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU2', 'TRUE')              AS NumberOfODU2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU2', 'FALSE')             AS NumberOfODU2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU2e', 'TRUE')             AS NumberOfODU2eConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU2e', 'FALSE')            AS NumberOfODU2eNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU2f', 'TRUE')             AS NumberOfODU2fConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU2f', 'FALSE')            AS NumberOfODU2fNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU3', 'TRUE')              AS NumberOfODU3Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU3', 'FALSE')             AS NumberOfODU3NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU3e1', 'TRUE')            AS NumberOfODU3e1Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU3e1', 'FALSE')           AS NumberOfODU3e1NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU3e2', 'TRUE')            AS NumberOfODU3e2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU3e2', 'FALSE')           AS NumberOfODU3e2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU4', 'TRUE')              AS NumberOfODU4Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU4', 'FALSE')             AS NumberOfODU4NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ADSL', 'TRUE')              AS NumberOfADSLConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ADSL', 'FALSE')             AS NumberOfADSLNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GPON', 'TRUE')              AS NumberOfGPONConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GPON', 'FALSE')             AS NumberOfGPONNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ADSL2PLUS', 'TRUE')         AS NumberOfADSL2PLUSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ADSL2PLUS', 'FALSE')        AS NumberOfADSL2PLUSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'VDSL2', 'TRUE')             AS NumberOfVDSL2Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'VDSL2', 'FALSE')            AS NumberOfVDSL2NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'POTS', 'TRUE')              AS NumberOfPOTSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'POTS', 'FALSE')             AS NumberOfPOTSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ISDN', 'TRUE')              AS NumberOfISDNConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ISDN', 'FALSE')             AS NumberOfISDNNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'RF', 'TRUE')                AS NumberOfRFConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'RF', 'FALSE')               AS NumberOfRFNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU0', 'TRUE')              AS NumberOfODU0Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODU0', 'FALSE')             AS NumberOfODU0NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODUFlex', 'TRUE')           AS NumberOfODUFlexConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ODUFlex', 'FALSE')          AS NumberOfODUFlexNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU1e', 'TRUE')             AS NumberOfOTU1eConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU1e', 'FALSE')            AS NumberOfOTU1eNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU3e1', 'TRUE')            AS NumberOfOTU3e1Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OTU3e1', 'FALSE')           AS NumberOfOTU3e1NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC100', 'TRUE')             AS NumberOfFC100Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC100', 'FALSE')            AS NumberOfFC100NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC200', 'TRUE')             AS NumberOfFC200Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC200', 'FALSE')            AS NumberOfFC200NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC400', 'TRUE')             AS NumberOfFC400Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC400', 'FALSE')            AS NumberOfFC400NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC800', 'TRUE')             AS NumberOfFC800Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC800', 'FALSE')            AS NumberOfFC800NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC1200', 'TRUE')            AS NumberOfFC1200Connected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FC1200', 'FALSE')           AS NumberOfFC1200NotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TENGELAN', 'TRUE')          AS NumberOfTENGELANConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TENGELAN', 'FALSE')         AS NumberOfTENGELANNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TENGEWAN', 'TRUE')          AS NumberOfTENGEWANConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TENGEWAN', 'FALSE')         AS NumberOfTENGEWANNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICON', 'TRUE')             AS NumberOfFICONConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICON', 'FALSE')            AS NumberOfFICONNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICONEXPRESS', 'TRUE')      AS NumberOfFICONEXPRESSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICONEXPRESS', 'FALSE')     AS NumberOfFICONEXPRESSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICON4G', 'TRUE')           AS NumberOfFICON4GConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICON4G', 'FALSE')          AS NumberOfFICON4GNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICON8G', 'TRUE')           AS NumberOfFICON8GConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FICON8G', 'FALSE')          AS NumberOfFICON8GNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ESCON', 'TRUE')             AS NumberOfESCONConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ESCON', 'FALSE')            AS NumberOfESCONNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'HD_SDI', 'TRUE')            AS NumberOfHDSDIConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'HD_SDI', 'FALSE')           AS NumberOfHDSDINotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DVB_ASI', 'TRUE')           AS NumberOfDVBASIConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DVB_ASI', 'FALSE')          AS NumberOfDVBASINotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SDI', 'TRUE')               AS NumberOfSDIConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SDI', 'FALSE')              AS NumberOfSDINotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FDDI', 'TRUE')              AS NumberOfFDDIConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'FDDI', 'FALSE')             AS NumberOfFDDINotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, '_3G_SDI', 'TRUE')           AS NumberOf3GSDIConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, '_3G_SDI', 'FALSE')          AS NumberOf3GSDINotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ALARM', 'TRUE')             AS NumberOfALARMConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ALARM', 'FALSE')            AS NumberOfALARMNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Clock', 'TRUE')             AS NumberOfClockConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Clock', 'FALSE')            AS NumberOfClockNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DCM_IN', 'TRUE')            AS NumberOfDCMINConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DCM_IN', 'FALSE')           AS NumberOfDCMINNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DCM_OUT', 'TRUE')           AS NumberOfDCMOUTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DCM_OUT', 'FALSE')          AS NumberOfDCMOUTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Line_IN', 'TRUE')           AS NumberOfLineINConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Line_IN', 'FALSE')          AS NumberOfLineINNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Line_OUT', 'TRUE')          AS NumberOfLineOUTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Line_OUT', 'FALSE')         AS NumberOfLineOUTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Main_Line', 'TRUE')         AS NumberOfMain_LineConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Main_Line', 'FALSE')        AS NumberOfMain_LineNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'MON_IN', 'TRUE')            AS NumberOfMONINConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'MON_IN', 'FALSE')           AS NumberOfMONINNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'MON_OUT', 'TRUE')           AS NumberOfMONOUTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'MON_OUT', 'FALSE')          AS NumberOfMONOUTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'phone', 'TRUE')             AS NumberOfphoneConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'phone', 'FALSE')            AS NumberOfphoneNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Protection_Line', 'TRUE')   AS NumberOfProtection_LineConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'Protection_Line', 'FALSE')  AS NumberOfProtection_LineNotConnected
        ,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TimeSignal', 'TRUE')        AS NumberOfTimeSignalConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'TimeSignal', 'FALSE')       AS NumberOfTimeSignalNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'VOA', 'TRUE')               AS NumberOfVOAConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'VOA', 'FALSE')              AS NumberOfVOANotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_Even_Band', 'TRUE')     AS NumberOfWDMEvenBandConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_Even_Band', 'FALSE')    AS NumberOfWDMEvenBandNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_IN', 'TRUE')            AS NumberOfWDMINConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_IN', 'FALSE')           AS NumberOfWDMINNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_Odd_Band', 'TRUE')      AS NumberOfWDMOddBandConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_Odd_Band', 'FALSE')     AS NumberOfWDMOddBandNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_OUT', 'TRUE')           AS NumberOfWDMOUTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'WDM_OUT', 'FALSE')          AS NumberOfWDMOUTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'XGPON', 'TRUE')             AS NumberOfXGPONConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'XGPON', 'FALSE')            AS NumberOfXGPONNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'NGPON', 'TRUE')             AS NumberOfNGPONConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'NGPON', 'FALSE')            AS NumberOfNGPONNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, '_10GPON', 'TRUE')           AS NumberOf10GPONConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, '_10GPON', 'FALSE')          AS NumberOf10GPONNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ONT', 'TRUE')               AS NumberOfONTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'ONT', 'FALSE')              AS NumberOfONTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OLT', 'TRUE')               AS NumberOfOLTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'OLT', 'FALSE')              AS NumberOfOLTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'POS', 'TRUE')               AS NumberOfPOSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'POS', 'FALSE')              AS NumberOfPOSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'CPOS', 'TRUE')              AS NumberOfCPOSConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'CPOS', 'FALSE')             AS NumberOfCPOSNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'EXPI', 'TRUE')              AS NumberOfEXPIConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'EXPI', 'FALSE')             AS NumberOfEXPINotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'EXPO', 'TRUE')              AS NumberOfEXPOConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'EXPO', 'FALSE')             AS NumberOfEXPONotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'AM', 'TRUE')                AS NumberOfAMConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'AM', 'FALSE')               AS NumberOfAMNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DM', 'TRUE')                AS NumberOfDMConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'DM', 'FALSE')               AS NumberOfDMNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'xDSL', 'TRUE')              AS NumberOfxDSLConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'xDSL', 'FALSE')             AS NumberOfxDSLNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'HDSL', 'TRUE')              AS NumberOfHDSLConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'HDSL', 'FALSE')             AS NumberOfHDSLNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'VDSL', 'TRUE')              AS NumberOfVDSLConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'VDSL', 'FALSE')             AS NumberOfVDSLNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'RPR', 'TRUE')               AS NumberOfRPRConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'RPR', 'FALSE')              AS NumberOfRPRNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'COMBO', 'TRUE')             AS NumberOfCOMBOConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'COMBO', 'FALSE')            AS NumberOfCOMBONotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GFAST', 'TRUE')             AS NumberOfGFASTConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'GFAST', 'FALSE')            AS NumberOfGFASTNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SHDSL', 'TRUE')             AS NumberOfSHDSLConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'SHDSL', 'FALSE')            AS NumberOfSHDSLNotConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'IF', 'TRUE')                AS NumberOfIFConnected,
        nodeisconnected(ne_view.node_id, ne_view.node_type, 'IF', 'FALSE')               AS NumberOfIFNotConnected,
        hsite.objectid                                                                   AS hub_site_object_id,
        site.objectid                                                                    AS site_id,
        ni.versionid,
        zone.name AS zone_name,
        ne_view.objectid
    FROM
        ne_view
        LEFT JOIN nodeinterface ni ON ne_view.node_id = ni.nodeid
        LEFT JOIN site ON site.siteid = ne_view.siteid
        LEFT JOIN site          hsite ON site.parenthubsiteid = hsite.siteid
		LEFT JOIN Zone  ON Zone.zone_id = SITE.zone_id
    GROUP BY
        ne_view.model,
        ne_view.name,
        ne_view.netype,
        ne_view.node_id,
        ne_view.objectid,
        ne_view.node_type,
        ni.interfacename,
        to_char(ni.tr_link_id),
        ni.interfacetype,
        hsite.objectid,
        site.objectid,
        zone.name,
        ni.versionid,
         ne_view.objectid;
