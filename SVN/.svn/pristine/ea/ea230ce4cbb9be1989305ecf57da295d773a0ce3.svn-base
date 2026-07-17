CREATE OR REPLACE VIEW UCMDB_HQ_CE_RELATION_VW AS
WITH monitored_cte AS (
    SELECT
        ei.ElementId,
        ei.Value AS monitored,
        ROW_NUMBER() OVER (
            PARTITION BY ei.ElementId
            ORDER BY ei.Value
            ) AS rn
    FROM ELEMENTADDITIONALINFO ei
    WHERE ei.Attribute = 'Monitored'
),
     loopback_cte AS (
         SELECT
             ni.nodeid,
             ip.ipAddress AS loopback_ip,
             ROW_NUMBER() OVER (
                 PARTITION BY ni.nodeid
                 ORDER BY ip.versionid DESC
                 ) AS rn
         FROM NODEINTERFACE ni
                  JOIN IPDATA ip ON ni.ipdataid = ip.ipdataid
         WHERE ni.interfacename = 'LoopBack0'
     )
SELECT
    hq_ce.*,
    c1.customer_name AS ce_customer_name,
    c2.customer_name AS hq_customer_name,
    c1.customer_id AS ce_customer_nameid,
    c2.customer_id AS hq_customer_nameid,
    ce_router.name AS ce_ne_name,
    ce_manuf.name AS ce_vendor,
    hq_manuf.name AS hq_vendor,
    hq_router.name AS hq_ne_name,
    ce_router.routerid AS cenodeid,
    hq_router.routerid AS hqnodeid,
    m.monitored,
    ce_loop.loopback_ip AS ce_loopback_ip,
    hq_loop.loopback_ip AS hq_loopback_ip,
    ce_router.objectid AS ce_ne_id,
    hq_router.objectid AS hq_ne_id,
    NULL AS probeId,
    NULL AS probename,
    NULL AS probeowner,
    NULL AS routerprobename,
    status.name AS Net_Status_name
FROM HQ_CE_RELATION hq_ce
         LEFT JOIN CUSTOMER c1 ON c1.id = hq_ce.customer_id
         LEFT JOIN CUSTOMER c2 ON c2.id = hq_ce.hq_customer_id
         LEFT JOIN ROUTER ce_router ON ce_router.routerid = hq_ce.ce_id
         LEFT JOIN ROUTER hq_router ON hq_router.routerid = hq_ce.hq_id
         LEFT JOIN ROUTERTYPE ce_routertype
                   ON ce_router.routertypeid = ce_routertype.routertypeid
         LEFT JOIN ROUTERTYPE hq_routertype
                   ON hq_router.routertypeid = hq_routertype.routertypeid
         LEFT JOIN MANUFACTURER ce_manuf
                   ON ce_routertype.manufacturerid = ce_manuf.manufacturerid
         LEFT JOIN MANUFACTURER hq_manuf
                   ON hq_routertype.manufacturerid = hq_manuf.manufacturerid
         LEFT JOIN NEPSTATUS status
                   ON status.id = hq_ce.net_status
         LEFT JOIN monitored_cte m
                   ON m.ElementId = hq_ce.CE_ID
                       AND m.rn = 1
         LEFT JOIN loopback_cte ce_loop
                   ON ce_loop.nodeid = hq_ce.CE_ID
                       AND ce_loop.rn = 1
         LEFT JOIN loopback_cte hq_loop
                   ON hq_loop.nodeid = hq_ce.HQ_ID
                       AND hq_loop.rn = 1;
