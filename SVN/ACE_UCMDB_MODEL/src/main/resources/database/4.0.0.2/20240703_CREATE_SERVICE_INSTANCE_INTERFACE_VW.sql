CREATE OR REPLACE VIEW ucmdb_serviceinstanceinterface_vw AS
    SELECT
        sii.id,
        sii.nodeinterfaceid,
        sii.serviceinstancetype,
        sii.serviceinstanceid,
        sii.encapsulation,
        CASE
            WHEN sii.bridgedomain IS NOT NULL THEN
                    CASE
                        WHEN sii.bridgedomain = 'from-encapsulation' THEN
                            sii.bridgedomain
                        ELSE
                            li.interfacename
                    END
            ELSE
                NULL
        END              AS bridgedomain,
        sii.state,
        sii.rewrite,
        to_char(sii.vid) AS vid,
        ni.interfacename,
        router.routerid  AS node_id,
        router.name      AS node_name,
        router.objectid  AS node_object_id,
        'Router'         AS ne_type
    FROM
             serviceinstanceinterface sii
        INNER JOIN nodeinterface ni ON ni.nodeinterfaceid = sii.nodeinterfaceid
        LEFT JOIN nodeinterface li ON li.nodeinterfaceid = sii.bridgedomain
                                      AND li.nodeid IS NOT NULL
        INNER JOIN router        router ON router.routerid = ni.nodeid
                                    AND ni.nodeid IS NOT NULL
    WHERE
        sii.bridgedomain = 'from-encapsulation'
        OR li.nodeinterfaceid IS NOT NULL
        AND li.logicalinterfacetype != 'Bridging Domain Interface'
    UNION
    SELECT
        sii.id,
        sii.nodeinterfaceid,
        sii.serviceinstancetype,
        sii.serviceinstanceid,
        sii.encapsulation,
        CASE
            WHEN sii.bridgedomain IS NOT NULL THEN
                    CASE
                        WHEN sii.bridgedomain = 'from-encapsulation' THEN
                            sii.bridgedomain
                        ELSE
                            li.interfacename
                    END
            ELSE
                NULL
        END             AS bridgedomain,
        sii.state,
        sii.rewrite,
        to_char(sii.vid),
        ni.interfacename,
        router.routerid AS node_id,
        router.name     AS node_name,
        router.objectid AS node_object_id,
        'Router'        AS ne_type
    FROM
             serviceinstanceinterface sii
        INNER JOIN nodeinterface ni ON ni.nodeinterfaceid = sii.nodeinterfaceid
        INNER JOIN nodeboard     nb ON nb.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet   cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN router        router ON router.routerid = cab.nodeid
                                    AND ni.dtype = 'NodeInterface'
        LEFT JOIN nodeinterface li ON li.nodeinterfaceid = sii.bridgedomain
                                      AND li.nodeid IS NOT NULL
    WHERE
        sii.bridgedomain = 'from-encapsulation'
        OR li.nodeinterfaceid IS NOT NULL
        AND li.logicalinterfacetype != 'Bridging Domain Interface';