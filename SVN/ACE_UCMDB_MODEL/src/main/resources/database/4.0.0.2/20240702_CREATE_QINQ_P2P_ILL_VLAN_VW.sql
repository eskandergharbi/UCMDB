CREATE OR REPLACE VIEW ucmdb_qinq_p2p_ill_vlan_vw AS
SELECT
        qinq_vlan."ID",qinq_vlan."SERVICE_OUTER_VLAN_ID",qinq_vlan."INNER_VLAN",qinq_vlan."CUSTOMER_ID",qinq_vlan."SERVICE_ACCOUNT_ID",qinq_vlan."SERVICE_BANDWIDTH_ID",qinq_vlan."SERVICE_BANDWIDTH_STATUS",qinq_vlan."EXCHANGE",qinq_vlan."REMARK",qinq_vlan."ACTIVATION_STATUS",qinq_vlan."CONNECTION_TYPE",qinq_vlan."CREATE_DATE",qinq_vlan."INSERTEDBY",qinq_vlan."INSERTDATE",qinq_vlan."CHANGEDBY",qinq_vlan."CHANGEDATE",qinq_vlan."EXTERNAL_CODE",qinq_vlan."NET_STATUS",qinq_vlan."SUBNETSTATUS",qinq_vlan."IMPORTED_DATE",qinq_vlan."IMPORTED_BY",
        customer.customer_name,
        service_account.account_number,
        service_account.id as account_number_id,
        bandwidth.id as BANDWIDTH_ID,
        bandwidth.bw_name,
        qinq_outer.service_type || '(' || qinq_outer.outer_vlan || ')' AS serviceVlan,
        qinq_outer.service_type,
        qinq_outer.outer_vlan
        
    FROM
        qinq_p2p_ill_vlan       qinq_vlan
        LEFT JOIN customer                customer ON qinq_vlan.customer_id = customer.id
        LEFT JOIN service_account         service_account ON qinq_vlan.service_account_id = service_account.id
        LEFT JOIN service_bandwidth       bandwidth ON qinq_vlan.service_bandwidth_id = bandwidth.id
        LEFT JOIN qinq_service_outer_vlan qinq_outer ON qinq_vlan.service_outer_vlan_id = qinq_outer.id;