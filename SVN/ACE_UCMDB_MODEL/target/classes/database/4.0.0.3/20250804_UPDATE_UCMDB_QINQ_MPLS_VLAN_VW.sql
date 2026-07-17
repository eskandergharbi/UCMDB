 CREATE OR REPLACE VIEW UCMDB_QINQ_MPLS_VLAN_VW AS
   SELECT
        qinq_vlan.*,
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