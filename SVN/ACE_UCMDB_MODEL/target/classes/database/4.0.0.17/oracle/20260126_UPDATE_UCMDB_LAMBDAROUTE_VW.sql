CREATE OR REPLACE VIEW UCMDB_LAMBDAROUTE_VW AS
WITH interface_parsed AS (
    SELECT
        lrh.ID,
        lrh.LAMBDAROUTEID,
        lrh.NODE1ID,
        lrh.NODE2ID,
        lrh.INTERFACE1KEY,
        lrh.INTERFACE2KEY,
        lrh.INDEXONROUTE,
        lrh.ISHOPDEFECTED,
        lrh.LAMBDADIRECTION,
        TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 1)) AS n1_cabinet,
        TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 2)) AS n1_shelf,
        CASE
            WHEN LENGTH(lrh.INTERFACE1KEY) - LENGTH(REPLACE(lrh.INTERFACE1KEY, '/', '')) = 5 THEN
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 4))  
            ELSE
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 3))  
            END AS n1_slot,
        CASE
            WHEN LENGTH(lrh.INTERFACE1KEY) - LENGTH(REPLACE(lrh.INTERFACE1KEY, '/', '')) = 5 THEN
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 5))  
            ELSE
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 4))  
            END AS n1_board,
        CASE
            WHEN LENGTH(lrh.INTERFACE1KEY) - LENGTH(REPLACE(lrh.INTERFACE1KEY, '/', '')) = 5 THEN
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 6)) 
            ELSE
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE1KEY, '[^/]+', 1, 5))  
            END AS n1_port,
        TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 1)) AS n2_cabinet,
        TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 2)) AS n2_shelf,
        CASE
            WHEN LENGTH(lrh.INTERFACE2KEY) - LENGTH(REPLACE(lrh.INTERFACE2KEY, '/', '')) = 5 THEN
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 4))
            ELSE
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 3))
            END AS n2_slot,
        CASE
            WHEN LENGTH(lrh.INTERFACE2KEY) - LENGTH(REPLACE(lrh.INTERFACE2KEY, '/', '')) = 5 THEN
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 5))
            ELSE
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 4))
            END AS n2_board,
        CASE
            WHEN LENGTH(lrh.INTERFACE2KEY) - LENGTH(REPLACE(lrh.INTERFACE2KEY, '/', '')) = 5 THEN
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 6))
            ELSE
                TO_NUMBER(REGEXP_SUBSTR(lrh.INTERFACE2KEY, '[^/]+', 1, 5))
            END AS n2_port
    FROM LAMBDAROUTEHOP lrh
    WHERE lrh.INTERFACE1KEY IS NOT NULL
      AND lrh.INTERFACE2KEY IS NOT NULL
)
SELECT
    ip.ID,
    lr.ID AS lambda_route_id,
    lr.VERSIONID,
    lr.NAME,
    lr.LAMBDA,
    lr.LAMBDAMODE,
    lr.FREQUENCY,
    ip.INDEXONROUTE,
    ip.ISHOPDEFECTED,
    ip.LAMBDADIRECTION,
    n1.NAME AS node_1_name,
    n2.NAME AS node_2_name,
    s1.NAME AS start_site_name,
    s2.NAME AS end_site_name,
    tl.OBJECTID AS link_id,
    tl.NAME AS link_name,
    nsl1.SLOTINDEX AS slot1,
    nsl2.SLOTINDEX AS slot2,
    bt1.BOARDTYPECODE AS board1,
    bt2.BOARDTYPECODE AS board2,
    ni1.INTERFACENAME AS nodeinterface1,
    ni2.INTERFACENAME AS nodeinterface2,
    ip.INTERFACE1KEY AS start_line_interface,
    ip.INTERFACE2KEY AS end_line_interface
FROM
    interface_parsed ip
        INNER JOIN LAMBDAROUTE lr ON ip.LAMBDAROUTEID = lr.ID
        INNER JOIN WDM n1 ON ip.NODE1ID = n1.WDMID
        INNER JOIN WDM n2 ON ip.NODE2ID = n2.WDMID
        LEFT JOIN SITE s1 ON n1.SITEID = s1.SITEID AND s1.VERSIONID = lr.VERSIONID
        LEFT JOIN SITE s2 ON n2.SITEID = s2.SITEID AND s2.VERSIONID = lr.VERSIONID
        -- Node 1 interface chain
        LEFT JOIN NODECABINET nc1 ON nc1.NODEID = ip.NODE1ID AND nc1.CABINETINDEX = ip.n1_cabinet
        LEFT JOIN NODESHELF nsh1 ON nsh1.CABINETID = nc1.CABINETID AND nsh1.SHELFINDEX = ip.n1_shelf
        LEFT JOIN NODESLOT nsl1 ON nsl1.SHELFID = nsh1.SHELFID AND nsl1.SLOTINDEX = ip.n1_slot
        LEFT JOIN NODEBOARD nb1 ON nb1.SLOTID = nsl1.SLOTID AND nb1.BOARDINDEXONSLOT = ip.n1_board
        LEFT JOIN NODEINTERFACE ni1 ON ni1.NODEBOARDID = nb1.NODEBOARDID AND ni1.INTERFACEINDEX = ip.n1_port
        -- Node 2 interface chain
        LEFT JOIN NODECABINET nc2 ON nc2.NODEID = ip.NODE2ID AND nc2.CABINETINDEX = ip.n2_cabinet
        LEFT JOIN NODESHELF nsh2 ON nsh2.CABINETID = nc2.CABINETID AND nsh2.SHELFINDEX = ip.n2_shelf
        LEFT JOIN NODESLOT nsl2 ON nsl2.SHELFID = nsh2.SHELFID AND nsl2.SLOTINDEX = ip.n2_slot
        LEFT JOIN NODEBOARD nb2 ON nb2.SLOTID = nsl2.SLOTID AND nb2.BOARDINDEXONSLOT = ip.n2_board
        LEFT JOIN NODEINTERFACE ni2 ON ni2.NODEBOARDID = nb2.NODEBOARDID AND ni2.INTERFACEINDEX = ip.n2_port
        -- Board types and transmission link
        LEFT JOIN BOARDTYPE bt1 ON bt1.BOARDTYPEID = nb1.BOARDTYPECODE
        LEFT JOIN BOARDTYPE bt2 ON bt2.BOARDTYPEID = nb2.BOARDTYPECODE
        LEFT JOIN TRANSMISSIONLINK tl ON
        ni1.NODEINTERFACEID IS NOT NULL
            AND ni2.NODEINTERFACEID IS NOT NULL
            AND (
            (tl.NODEINTERFACE1ID = ni1.NODEINTERFACEID AND tl.NODEINTERFACE2ID = ni2.NODEINTERFACEID)
                OR
            (tl.NODEINTERFACE1ID = ni2.NODEINTERFACEID AND tl.NODEINTERFACE2ID = ni1.NODEINTERFACEID)
            )
