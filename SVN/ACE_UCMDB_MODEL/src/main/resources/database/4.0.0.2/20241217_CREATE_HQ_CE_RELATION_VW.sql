create or replace view UCMDB_HQ_CE_RELATION_VW as
  SELECT
		hq_ce.*,
        c1.customer_name AS ce_customer_name,
        c2.customer_name AS hq_customer_name,
        c1.customer_id AS ce_customer_nameid,
        c2.customer_id as hq_customer_nameid,
        ce_ne.name       AS ce_ne_name,
        ce_ne.manufacturer as CE_vendor,
        ce_ne.manufacturer as hq_vendor,
        hq_ne.name       AS hq_ne_name,
        ce_ne.node_id as cenodeid,
        hq_ne.node_id as hqnodeid,
        null as monitored,
        null as ce_loopback_ip,
        null as hq_loopback_ip,
        ce_ne.objectid as ce_ne_id,
        hq_ne.objectid as hq_ne_id,
        null as probeId,
        null as probename,
        null as probeowner,
        null as routerprobename,
        status.name as Net_Status_name
    FROM
        hq_ce_relation hq_ce                                                                                                                    
        LEFT JOIN customer       c1 ON c1.id = hq_ce.customer_id
        LEFT JOIN customer       c2 ON c2.id = hq_ce.hq_customer_id
        LEFT JOIN ne_view       ce_ne ON ce_ne.node_id = hq_ce.ce_id
        LEFT JOIN ne_view        hq_ne ON hq_ne.node_id = hq_ce.hq_id
        LEFT JOIN NEPstatus status ON status.id = hq_ce.net_status;