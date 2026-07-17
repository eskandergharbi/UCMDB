CREATE OR REPLACE VIEW UCMDB_ILL_VW AS
SELECT
    ill.ACCOUNT_NUMBER as ACCOUNT_NUMBER,
    ill.CHANGEDATE as CHANGEDATE,
    ill.CHANGEDBY as CHANGEDBY,
    ill.CUSTOMER_IP as CUSTOMER_IP,
    ill.DATE_OF_SERVICE as DATE_OF_SERVICE,
    ill.FULL_NAME as FULL_NAME,
    ill.ID as ID,
    ill.INSERTDATE as INSERTDATE,
    ill.INSERTEDBY as INSERTEDBY,
    ill.NETWORK_ROUTED as NETWORK_ROUTED,
    ill.NET_STATUS as NET_STATUS,
    ill.OMANTEL_IP as OMANTEL_IP,
    ill.REMARK as REMARK,
    ill.SUBNETSTATUS as SUBNETSTATUS,
        customer.external_code as external_code,
        CASE
            WHEN customer.customer_name IS NULL THEN
                ill.customer_name
            ELSE
                customer.customer_name
        END AS customer_name,
        sa.ID as account_number_id,
    SUBSTR("OMANTEL_IP", 1, INSTR("OMANTEL_IP", '/') - 1) AS OmanTel_IPAddress,
    SUBSTR("OMANTEL_IP", INSTR("OMANTEL_IP", '/') + 1) AS OmanTel_IPPrefix,
        SUBSTR("CUSTOMER_IP", 1, INSTR("CUSTOMER_IP", '/') - 1) AS CUSTOMER_IPAddress,
    SUBSTR("CUSTOMER_IP", INSTR("CUSTOMER_IP", '/') + 1) AS CUSTOMER_IPPrefix 
    FROM
        ill             ill
        left JOIN service_account sa ON ill.account_number = sa.account_number
        left join customer        customer ON sa.customer_id = customer.id;