CREATE OR REPLACE VIEW UCMDB_PUBLIC_IP_PREFIX_VW AS
SELECT
    pip.*,
    SUBSTR("IP", 1, INSTR("IP", '/') - 1) AS IPAddress,
    SUBSTR("IP", INSTR("IP", '/') + 1) AS IPPrefix 
FROM
    public_ip_prefix pip;