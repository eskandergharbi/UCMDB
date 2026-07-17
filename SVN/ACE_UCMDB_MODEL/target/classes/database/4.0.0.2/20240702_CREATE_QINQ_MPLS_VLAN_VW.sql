CREATE OR REPLACE VIEW ucmdb_qinq_mpls_vlan_vw AS
SELECT
        qinq_vlan."ID",qinq_vlan."CUSTOMER_VLAN_ID",qinq_vlan."INNER_VLAN",qinq_vlan."SERVICE_ACCOUNT_ID",qinq_vlan."SITE_ID",qinq_vlan."VERSION_ID",qinq_vlan."SITE_COMMENT",qinq_vlan."EXCHANGE",qinq_vlan."SERVICE_BANDWIDTH_ID",qinq_vlan."SERVICE_BANDWIDTH_STATUS",qinq_vlan."REMARK",qinq_vlan."ACTIVATION_STATUS",qinq_vlan."CONNECTION_TYPE",qinq_vlan."VLAN_CREATE_DATE",qinq_vlan."INSERTEDBY",qinq_vlan."INSERTDATE",qinq_vlan."CHANGEDBY",qinq_vlan."CHANGEDATE",qinq_vlan."EXTERNAL_CODE",qinq_vlan."NET_STATUS",qinq_vlan."SUBNETSTATUS",qinq_vlan."IMPORTED_BY",qinq_vlan."IMPORT_DATE",
        customer.customer_name,
        service_account.account_number,
        bandwidth.id as bandwidth_id,
        bandwidth.bw_name,
        cvlan.service_vlan
    FROM
        qinq_mpls_vlan    qinq_vlan

        LEFT JOIN service_account   service_account ON qinq_vlan.service_account_id = service_account.id
        LEFT JOIN service_bandwidth bandwidth ON qinq_vlan.service_bandwidth_id = bandwidth.id
        LEFT JOIN qinq_customer_vlan cvlan ON qinq_vlan.customer_vlan_id = cvlan.id
        LEFT JOIN customer          customer ON cvlan.customer_id = customer.id;