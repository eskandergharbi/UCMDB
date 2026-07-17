ALTER VIEW  UCMDB_LOGICAL_INTERFACE_VW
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
    ne_view.node_id                              AS node_id,
    NULL                                        AS nodeboardid,
    NULL                                        AS boardtypecode,
    nodeinterface.nodeinterfaceid                AS id,
    nodeinterface.ipdataid                       AS ipdataid,
    nodeinterface.interfacename                  AS node_index,
    ne_view.objectid                             AS node_object_id,
    ne_view.versionid                            AS versionid,
    ne_view.name                                 AS node_name,
    ne_view.node_type                            AS node_type,
    site.objectid                                AS site_id,
    z.name                                       AS zone_name,
    nodeinterface.serial                         AS serial_number,
    nodeinterface.realportname                   AS realportname,
    nodeinterface.realportname                   AS port_caption,
    nodeinterface.interfacetype                  AS model_identifier,
    -1                                          AS cabinetindex,
    -1                                          AS slotindex,
    nodeinterface.interfaceindex                 AS interfaceindex,
    nodeinterface.interfacename                  AS interfacename,
    CAST(nodeinterface.vlanid AS VARCHAR(50))    AS vlanid,
    CAST(nodeinterface.cvlanid AS VARCHAR(50))   AS cvlanid,
    CAST(nodeinterface.vlansettrunk AS VARCHAR(50)) AS vlansettrunk,
    nodeinterface.actualdemandsmbps              AS actualdemandsmbps,
    nodeinterface.sfpdescription                 AS sfpdescription,
    ''                                          AS caption,
    -1                                          AS shelfindex,
    nodeinterface.interfacetype                  AS interfacetype,
    nodeinterface.dtype                          AS dtype,
    nodeinterface.isDeviceManagement             AS isDeviceManagement,
    nodeinterface.description                    AS description,
    ipdata.ipaddress                             AS ip_data_address,
    ipdata.mask                                  AS ip_data_mask,
    ipdata.gatweway                              AS gateway,
    ipdata.routedomain                           AS routedomain,

    CASE nodeinterface.nodestate
        WHEN 1 THEN 'UP'
        WHEN 2 THEN 'DOWN'
        WHEN 3 THEN 'DOWNDISABLED'
        WHEN 4 THEN 'DOWNNOTCONNECTED'
        WHEN 5 THEN 'DOWNMONITORING'
        WHEN 6 THEN 'DOWNERRDISABLED'
        WHEN 7 THEN 'DOWNFAULTY'
        ELSE 'UP'
    END                                         AS nodestate,

    CASE nodeinterface.adminstatus
        WHEN 0 THEN 'Shutdown'
        WHEN 1 THEN 'NO Shutdown'
        ELSE ''
    END                                         AS adminstatus,

    CAST(nodeinterface.physicaladdress AS VARCHAR(50)) AS mac,
    ipdatav6.prefix                              AS prefix,
    ipdatav6.networkinterfacename                AS ip_data_v6_interface_name,
    ipdatav6.ipaddress                           AS ip_v6_address,
    ipdatav6.gatweway                            AS gateway_v6,
    vpn.name                                     AS vrf,
    ipdatav6local.ipaddress                      AS link_local_ip_address,
    nodeinterface.port_channel_mode              AS port_channel_mode,
    nodeinterface.protocol                       AS protocol,
    nodeinterface.destination                    AS destination,
    nodeinterface.path                           AS path,
    nodeinterface.metric                         AS metric,
    nodeinterface.interfaceid                    AS interface_id,
    nodeinterface.logicalinterfacetype            AS logical_interface_type,
    nodeinterface.eastrprfairnessa1bw             AS east_rpr_fairness_a1_bw,
    nodeinterface.westrprfairnessa1bw             AS west_rpr_fairness_a1_bw,
    nodeinterface.eastrprfairnessallocbw          AS east_rpr_fairness_alloc_bw,
    nodeinterface.westrprfairnessallocbw          AS west_rpr_fairness_alloc_bw,
    nodeinterface.eastrprfairnessweight           AS east_rpr_fairness_weight,
    nodeinterface.westrprfairnessweight           AS west_rpr_fairness_weight,
    nodeinterface.eastrprfairnessreservedbw       AS east_rpr_fairness_reserved_bw,
    nodeinterface.westrprfairnessreservedbw       AS west_rpr_fairness_reserved_bw,
    nodeinterface.local_mac_address               AS local_mac_address,
    nodeinterface.east_neighbor_mac_address       AS east_neighbor_mac_address,
    nodeinterface.west_neighbor_mac_address       AS west_neighbor_mac_address,
    nodeinterface.rprtotalbw                      AS rpr_total_bw
FROM nodeinterface
INNER JOIN ne_view
    ON ne_view.node_id = nodeinterface.nodeid
LEFT JOIN site
    ON site.siteid = ne_view.siteid
LEFT JOIN zone z
    ON z.zone_id = site.zone_id
LEFT JOIN ipdata
    ON nodeinterface.ipdataid = ipdata.ipdataid
LEFT JOIN ip_data_v6 ipdatav6
    ON ipdatav6.ipdataid = nodeinterface.ipdatav6id
LEFT JOIN ip_data_v6 ipdatav6local
    ON ipdatav6local.ipdataid = nodeinterface.link_local_address
LEFT JOIN vpn
    ON vpn.vpnid = nodeinterface.vrf
WHERE nodeinterface.nodeid IS NOT NULL;
