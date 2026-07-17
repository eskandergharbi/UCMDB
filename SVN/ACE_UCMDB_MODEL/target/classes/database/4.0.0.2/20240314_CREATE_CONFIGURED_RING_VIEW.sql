CREATE OR REPLACE VIEW ucmdb_configured_ring_vw AS SELECT
    cr.*,
    nep.name AS net_status_name,
    r.NEROLE
    
    
FROM
    CONFIGURED_RING cr
    LEFT JOIN NepStatus    nep ON nep.id = cr.net_status
    LEFT JOIN Ring_NE r ON r.ringid = cr.ringid;