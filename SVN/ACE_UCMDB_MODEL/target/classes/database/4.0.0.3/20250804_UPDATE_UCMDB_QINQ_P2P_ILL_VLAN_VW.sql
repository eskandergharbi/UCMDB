CREATE OR REPLACE VIEW UCMDB_QINQ_P2P_ILL_VLAN_VW AS
SELECT
       qinq_vlan.*,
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