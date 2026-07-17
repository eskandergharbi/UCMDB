 CREATE OR REPLACE VIEW ucmdb_dot1q_vlan_vw AS
    SELECT
        dot1q.*,
        customer.customer_name,
        customer.customer_id as customer_uniq_id,
        service_account.account_number,
        bandwidth.bw_name,
         nep.name AS status_name
    FROM
        dot1q_vlan        dot1q
        LEFT JOIN customer          customer ON dot1q.customer_id = customer.id
        LEFT JOIN service_account   service_account ON dot1q.service_acct_id = service_account.id
        LEFT JOIN service_bandwidth bandwidth ON dot1q.bandwidth_id = bandwidth.id
        LEFT JOIN NepStatus    nep ON nep.id = dot1q.net_status;