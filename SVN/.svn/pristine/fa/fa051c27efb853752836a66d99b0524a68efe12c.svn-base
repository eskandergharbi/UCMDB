ALTER VIEW UCMDB_LOGICAL_INTERFACE_VW
(
    NODE_ID,
    NODEBOARDID,
    BOARDTYPECODE,
    ID,
    IPDATAID,
    IPDATAV6ID,
    NODE_INDEX,
    NODE_OBJECT_ID,
    VERSIONID,
    NODE_NAME,
    NODE_TYPE,
    SITE_ID,
    ZONE_NAME,
    SERIAL_NUMBER,
    REALPORTNAME,
    PORT_CAPTION,
    MODEL_IDENTIFIER,
    CABINETINDEX,
    SLOTINDEX,
    INTERFACEINDEX,
    INTERFACENAME,
    VLANID,
    CVLANID,
    VLANSETTRUNK,
    ACTUALDEMANDSMBPS,
    SFPDESCRIPTION,
    CAPTION,
    SHELFINDEX,
    INTERFACETYPE,
    DTYPE,
    ISDEVICEMANAGEMENT,
    DESCRIPTION,
    IP_DATA_ADDRESS,
    IP_DATA_MASK,
    GATEWAY,
    ROUTEDOMAIN,
    NODESTATE,
    ADMINSTATUS,
    MAC,
    PREFIX,
    IP_DATA_V6_INTERFACE_NAME,
    IP_V6_ADDRESS,
    GATEWAY_V6,
    VRF,
    LINK_LOCAL_IP_ADDRESS,
    PORT_CHANNEL_MODE,
    PROTOCOL,
    DESTINATION,
    PATH,
    METRIC,
    INTERFACE_ID,
    LOGICAL_INTERFACE_TYPE,
    EAST_RPR_FAIRNESS_A1_BW,
    WEST_RPR_FAIRNESS_A1_BW,
    EAST_RPR_FAIRNESS_ALLOC_BW,
    WEST_RPR_FAIRNESS_ALLOC_BW,
    EAST_RPR_FAIRNESS_WEIGHT,
    WEST_RPR_FAIRNESS_WEIGHT,
    EAST_RPR_FAIRNESS_RESERVED_BW,
    WEST_RPR_FAIRNESS_RESERVED_BW,
    LOCAL_MAC_ADDRESS,
    EAST_NEIGHBOR_MAC_ADDRESS,
    WEST_NEIGHBOR_MAC_ADDRESS,
    RPR_TOTAL_BW
)
AS
SELECT
    NE_VIEW.node_id                              AS node_id,
    NULL                                        AS nodeboardid,
    NULL                                        AS boardtypecode,
    NODEINTERFACE.nodeinterfaceid                AS id,
    NODEINTERFACE.ipdataid                       AS ipdataid,
    NODEINTERFACE.ipdatav6id                      AS ipdatav6id,
    NODEINTERFACE.interfacename                  AS node_index,
    NE_VIEW. objectid                             AS node_object_id,
    NE_VIEW.versionid                            AS versionid,
    NE_VIEW.name                                 AS node_name,
    NE_VIEW.node_type                            AS node_type,
    SITE.objectid                                AS site_id,
    Z.name                                       AS zone_name,
    NODEINTERFACE.serial                         AS serial_number,
    NODEINTERFACE.realportname                   AS realportname,
    NODEINTERFACE.realportname                   AS port_caption,
    NODEINTERFACE. interfacetype                  AS model_identifier,
    -1                                          AS cabinetindex,
    -1                                          AS slotindex,
    NODEINTERFACE.interfaceindex                 AS interfaceindex,
    NODEINTERFACE.interfacename                  AS interfacename,
    CAST(NODEINTERFACE.vlanid AS CHAR)           AS vlanid,
    CAST(NODEINTERFACE.cvlanid AS CHAR)          AS cvlanid,
    CAST(NODEINTERFACE.vlansettrunk AS CHAR)     AS vlansettrunk,
    NODEINTERFACE.actualdemandsmbps              AS actualdemandsmbps,
    NODEINTERFACE.sfpdescription                 AS sfpdescription,
    ''                                          AS caption,
    -1                                          AS shelfindex,
    NODEINTERFACE.interfacetype                  AS interfacetype,
    NODEINTERFACE.dtype                          AS dtype,
    NODEINTERFACE.isDeviceManagement             AS isDeviceManagement,
    NODEINTERFACE.description                    AS description,
    IPDATA.ipaddress                             AS ip_data_address,
    IPDATA.mask                                  AS ip_data_mask,
    IPDATA.gatweway                              AS gateway,
    IPDATA.routedomain                           AS routedomain,

    CASE NODEINTERFACE.nodestate
        WHEN 1 THEN 'UP'
        WHEN 2 THEN 'DOWN'
        WHEN 3 THEN 'DOWNDISABLED'
        WHEN 4 THEN 'DOWNNOTCONNECTED'
        WHEN 5 THEN 'DOWNMONITORING'
        WHEN 6 THEN 'DOWNERRDISABLED'
        WHEN 7 THEN 'DOWNFAULTY'
        ELSE 'UP'
    END                                         AS nodestate,

    CASE NODEINTERFACE.adminstatus
        WHEN 0 THEN 'Shutdown'
        WHEN 1 THEN 'NO Shutdown'
        ELSE ''
    END                                         AS adminstatus,

    CAST(NODEINTERFACE.physicaladdress AS CHAR)  AS mac,
    IPDATAV6.prefix                              AS prefix,
    IPDATAV6.networkinterfacename                AS ip_data_v6_interface_name,
    IPDATAV6.ipaddress                           AS ip_v6_address,
    IPDATAV6.gatweway                            AS gateway_v6,
    VPN.name                                     AS vrf,
    IPDATAV6LOCAL.ipaddress                      AS link_local_ip_address,
    NODEINTERFACE.port_channel_mode              AS port_channel_mode,
    NODEINTERFACE.protocol                       AS protocol,
    NODEINTERFACE.destination                    AS destination,
    NODEINTERFACE.path                           AS path,
    NODEINTERFACE.metric                         AS metric,
    NODEINTERFACE.interfaceid                    AS interface_id,
    NODEINTERFACE.logicalinterfacetype           AS logical_interface_type,
    NODEINTERFACE.eastrprfairnessa1bw            AS east_rpr_fairness_a1_bw,
    NODEINTERFACE.westrprfairnessa1bw            AS west_rpr_fairness_a1_bw,
    NODEINTERFACE. eastrprfairnessallocbw         AS east_rpr_fairness_alloc_bw,
    NODEINTERFACE.westrprfairnessallocbw         AS west_rpr_fairness_alloc_bw,
    NODEINTERFACE.eastrprfairnessweight          AS east_rpr_fairness_weight,
    NODEINTERFACE.westrprfairnessweight          AS west_rpr_fairness_weight,
    NODEINTERFACE.eastrprfairnessreservedbw      AS east_rpr_fairness_reserved_bw,
    NODEINTERFACE.westrprfairnessreservedbw      AS west_rpr_fairness_reserved_bw,
    NODEINTERFACE.local_mac_address              AS local_mac_address,
    NODEINTERFACE.east_neighbor_mac_address      AS east_neighbor_mac_address,
    NODEINTERFACE. west_neighbor_mac_address      AS west_neighbor_mac_address,
    NODEINTERFACE. rprtotalbw                     AS rpr_total_bw
FROM NODEINTERFACE
INNER JOIN NE_VIEW
    ON NE_VIEW.node_id = NODEINTERFACE.nodeid
LEFT JOIN SITE
    ON SITE.siteid = NE_VIEW.siteid
LEFT JOIN ZONE Z
    ON Z.zone_id = SITE.zone_id
LEFT JOIN IPDATA
    ON NODEINTERFACE.ipdataid = IPDATA. ipdataid
LEFT JOIN IP_DATA_V6 IPDATAV6
    ON IPDATAV6.ipdataid = NODEINTERFACE. ipdatav6id
LEFT JOIN IP_DATA_V6 IPDATAV6LOCAL
    ON IPDATAV6LOCAL.ipdataid = NODEINTERFACE.link_local_address
LEFT JOIN VPN
    ON VPN.vpnid = NODEINTERFACE.vrf
WHERE NODEINTERFACE.nodeid IS NOT NULL;