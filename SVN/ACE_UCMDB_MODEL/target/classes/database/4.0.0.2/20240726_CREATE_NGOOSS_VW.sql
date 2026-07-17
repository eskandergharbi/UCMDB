CREATE OR REPLACE VIEW ucmdb_ngooss_vw AS
SELECT
    ngooss.ADSL_NUMBER,
    ngooss.ASSIGNED_BY,
    ngooss.BANDWIDTH,
    ngooss.BANDWIDTH_UNIT,
    ngooss.CHANGEDATE,
    ngooss.CHANGEDBY,
    ngooss.CUSTOMER_ACCOUNT_NO,
    ngooss.DEVICE,
    ngooss.EXTERNAL_CODE,
    ngooss.ID,
    ngooss.INNER_VLAN,
    ngooss.INSERTDATE,
    ngooss.INSERTEDBY,
    ngooss.INTERFACE_TYPE,
    ngooss.IP_TYPE,
    ngooss.MSAN_MANAGEMENT_IP,
    ngooss.MSAN_NAME,
    ngooss.MSAN_PORT,
    ngooss.NET_STATUS,
    ngooss.NODE_DETAILS,
    ngooss.OMANTEL_PREFIX,
    ngooss.REMARK1,
    ngooss.REMARK2,
    ngooss.RIPE_PREFIX,
    ngooss.SERVICE_CATEGORY,
    ngooss.SERVICE_VLAN,
    ngooss.SITE_ID,
    ngooss.SITE_OBJECT_ID,
    ngooss.SUBNETSTATUS,
    ngooss.SUBNET_ASSIGNMENT,
    ngooss.SUBNET_DETAIL,
    ngooss.SUBNET_STATUS,
    ngooss.UPDATE_DATE,
    CASE
        WHEN customer.customer_name IS NULL THEN
            ngooss.customer_name
        ELSE
            customer.customer_name
    END                    AS customer_name,
    ngooss.customer_email  AS customer_email,
    CASE
        WHEN site.objectid IS NULL THEN
            ngooss.SITE_OBJECT_ID
        ELSE
            site.objectid
    END                    AS site_objectid,
    sa.id                  AS service_account_id,
    sa.account_number,
    sa.bandwidth           AS service_account_bandwidth,
    customer.customer_name AS customername
FROM
    ngooss_ipmanagement ngooss
    Inner JOIN service_account sa ON ngooss.customer_account_no = sa.account_number
    Inner JOIN customer customer ON sa.customer_id = customer.id
    Inner JOIN site site ON site.siteid = ngooss.site_id;