
  CREATE OR REPLACE VIEW  UCMDB_LOGICAL_INTERFACE_VW AS 
  SELECT
        ne_view.node_id                     AS node_id,
        NULL                                AS nodeboardid,
        NULL                                AS boardtypecode,
        nodeinterface.nodeinterfaceid       AS id,
        nodeinterface.ipdataid              AS ipdataid,
		nodeinterface.ipdatav6id              AS ipdatav6id,
        nodeinterface.interfacename         AS node_index,
        ne_view.objectid                    AS node_object_id,
        ne_view.versionid,
        ne_view.name                        AS node_name,
        ne_view.node_type                   AS node_type,
        site.objectid                       AS site_id,
        z.name                              AS zone_name,
        nodeinterface.serial                AS serial_number,
        nodeinterface.realportname          AS realportname,
        nodeinterface.realportname          AS port_caption,
        nodeinterface.interfacetype         AS model_identifier,
        - 1                                 AS cabinetindex,
        - 1                                 AS slotindex,
        nodeinterface.interfaceindex        AS interfaceindex,
        nodeinterface.interfacename         AS interfacename,
        to_char(nodeinterface.vlanid)       AS vlanid,
        to_char(nodeinterface.cvlanid)      AS cvlanid,
        to_char(nodeinterface.vlansettrunk) AS vlansettrunk,
        nodeinterface.actualdemandsmbps     AS ACTUALDEMANDSMBPS,
        nodeinterface.sfpdescription        AS sfpdescription,
        ''                                  AS caption,
        - 1                                 AS shelfindex,
        nodeinterface.interfacetype         AS interfacetype,
        nodeinterface.dtype                 AS dtype,
        nodeinterface.isDeviceManagement as isDeviceManagement,
        nodeinterface.description as description,
        ipdata.ipaddress as ip_data_address,
        ipdata.mask as ip_data_mask,
        ipdata.gatweway as gateway,
        ipdata.routedomain as routeDomain,
        CASE nodeinterface.nodestate
            WHEN 1 THEN
                'UP'
            WHEN 2 THEN
                'DOWN'
            WHEN 3 THEN
                'DOWNDISABLED'
            WHEN 4 THEN
                'DOWNNOTCONNECTED'
            WHEN 5 THEN
                'DOWNMONITORING'
            WHEN 6 THEN
                'DOWNERRDISABLED'
            WHEN 7 THEN
                'DOWNFAULTY'
            ELSE
                'UP'
        END                                    AS nodestate,
        CASE nodeinterface.adminstatus
            WHEN 0 THEN
                'Shutdown'
            WHEN 1 THEN
                'NO Shutdown'
            ELSE
                ''
        END                                    AS adminstatus,
        to_char(nodeinterface.physicaladdress) AS mac,
        ipdatav6.prefix as prefix,
        ipdatav6.networkinterfacename as ip_data_v6_interface_name,
        ipdatav6.ipaddress as ip_v6_address,
        ipdatav6.gatweway as gateway_v6,
        vpn.name as vrf,
        ipdatav6local.ipaddress as link_local_ip_address,
        nodeinterface.port_channel_mode as port_channel_mode,
        nodeinterface.protocol as protocol,
        nodeinterface.destination as destination,
        nodeinterface.path as path,
        nodeinterface.metric as metric,
        nodeinterface.interfaceid as interface_id,
        nodeinterface.logicalinterfacetype as logical_interface_type,
        nodeinterface.eastrprfairnessa1bw as east_rpr_fairness_a1_bw,
        nodeinterface.westrprfairnessa1bw as west_rpr_fairness_a1_bw,
        nodeinterface.eastrprfairnessallocbw as east_rpr_fairness_alloc_bw,
        nodeinterface.westrprfairnessallocbw as west_rpr_fairness_alloc_bw,
        nodeinterface.eastrprfairnessweight as east_rpr_fairness_weight,
        nodeinterface.westrprfairnessweight as west_rpr_fairness_weight,
        nodeinterface.eastrprfairnessreservedbw as east_rpr_fairness_reserved_bw,
        nodeinterface.westrprfairnessreservedbw as west_rpr_fairness_reserved_bw,
        nodeinterface.local_mac_address as local_mac_address,
        nodeinterface.east_neighbor_mac_address as east_neighbor_mac_address,
        nodeinterface.west_neighbor_mac_address as west_neighbor_mac_address,
        nodeinterface.rprtotalbw as rpr_total_bw
    FROM
             nodeinterface
        INNER JOIN ne_view ON ne_view.node_id = nodeinterface.nodeid
        LEFT JOIN site ON site.siteid = ne_view.siteid
        LEFT JOIN zone z ON z.zone_id = site.zone_id
        LEFT JOIN ipdata ipdata ON nodeinterface.ipdataid = ipdata.ipdataid
        LEFT JOIN IP_DATA_V6 ipdatav6 on ipdatav6.ipdataid=nodeinterface.ipdatav6id
        LEFT JOIN IP_DATA_V6 ipdatav6local on ipdatav6local.ipdataid=nodeinterface.link_local_address
        LEFT JOIN vpn vpn on vpn.vpnid=nodeinterface.vrf
    WHERE
        nodeinterface.nodeid IS NOT NULL;

