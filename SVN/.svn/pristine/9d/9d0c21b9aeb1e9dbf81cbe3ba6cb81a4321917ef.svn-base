CREATE OR REPLACE VIEW ucmdb_dhcp_ip_vw AS
SELECT
        dhcp_ip.*,
            SUBSTR("IP_AGGREGATE_BLOCK1", 1, INSTR("IP_AGGREGATE_BLOCK1", '/') - 1) AS IPAgg1Address,
            SUBSTR("IP_AGGREGATE_BLOCK1", INSTR("IP_AGGREGATE_BLOCK1", '/') + 1) AS IPAgg1Prefix,
            SUBSTR("IP_AGGREGATE_BLOCK2", 1, INSTR("IP_AGGREGATE_BLOCK2", '/') - 1) AS IPAgg2Address,
            SUBSTR("IP_AGGREGATE_BLOCK2", INSTR("IP_AGGREGATE_BLOCK2", '/') + 1) AS IPAgg2Prefix
    FROM
        dhcp_ip dhcp_ip