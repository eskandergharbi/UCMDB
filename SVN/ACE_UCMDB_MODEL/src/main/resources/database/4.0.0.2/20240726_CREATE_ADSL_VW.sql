CREATE OR REPLACE VIEW UCMDB_ADSL_VW AS
SELECT
        adsl.*,
        SUBSTR("MSAN_MANAGEMENT_IP", 1, INSTR("MSAN_MANAGEMENT_IP", '/') - 1) AS msanIPAddress,
        SUBSTR("STATIC_IP", INSTR("STATIC_IP", '/') + 1) AS staticIPAddress,
        SUBSTR("STATIC_IP", 1, INSTR("STATIC_IP", '/') - 1) AS staticIPPrefix
    FROM
        adsl adsl;