CREATE OR REPLACE VIEW ucmdb_lambdaroute_vw AS
SELECT
    lrh.ID,
    lr.VERSIONID,
    lr.NAME,
    lr.LAMBDA,
    lr.LAMBDAMODE,
    lr.FREQUENCY,
    lrh.INDEXONROUTE,
    lrh.ISHOPDEFECTED,
    lrh.LAMBDADIRECTION,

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

    lrh.INTERFACE1KEY AS startLineInterface,
    lrh.INTERFACE2KEY AS endLineInterface

FROM LAMBDAROUTEHOP lrh
         INNER JOIN LAMBDAROUTE lr
                    ON lrh.LAMBDAROUTEID = lr.ID

         INNER JOIN WDM n1 ON lrh.NODE1ID = n1.WDMID
         INNER JOIN WDM n2 ON lrh.NODE2ID = n2.WDMID

         LEFT JOIN SITE s1
                   ON n1.SITEID = s1.SITEID
                       AND s1.VERSIONID = lr.VERSIONID
         LEFT JOIN SITE s2
                   ON n2.SITEID = s2.SITEID
                       AND s2.VERSIONID = lr.VERSIONID

-- ===== NODE 1 =====
         LEFT JOIN NODECABINET nc1
                   ON nc1.NODEID = lrh.NODE1ID
                       AND nc1.CABINETINDEX =
                           CAST(SUBSTRING_INDEX(lrh.INTERFACE1KEY, '/', 1) AS UNSIGNED)

         LEFT JOIN NODESHELF nsh1
                   ON nsh1.CABINETID = nc1.CABINETID
                       AND nsh1.SHELFINDEX =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE1KEY, '/', 2), '/', -1) AS UNSIGNED)

         LEFT JOIN NODESLOT nsl1
                   ON nsl1.SHELFID = nsh1.SHELFID
                       AND nsl1.SLOTINDEX =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE1KEY, '/', 3), '/', -1) AS UNSIGNED)

         LEFT JOIN NODEBOARD nb1
                   ON nb1.SLOTID = nsl1.SLOTID
                       AND nb1.BOARDINDEXONSLOT =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE1KEY, '/', 4), '/', -1) AS UNSIGNED)

         LEFT JOIN NODEINTERFACE ni1
                   ON ni1.NODEBOARDID = nb1.NODEBOARDID
                       AND ni1.INTERFACEINDEX =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE1KEY, '/', 5), '/', -1) AS UNSIGNED)

-- ===== NODE 2 =====
         LEFT JOIN NODECABINET nc2
                   ON nc2.NODEID = lrh.NODE2ID
                       AND nc2.CABINETINDEX =
                           CAST(SUBSTRING_INDEX(lrh.INTERFACE2KEY, '/', 1) AS UNSIGNED)

         LEFT JOIN NODESHELF nsh2
                   ON nsh2.CABINETID = nc2.CABINETID
                       AND nsh2.SHELFINDEX =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE2KEY, '/', 2), '/', -1) AS UNSIGNED)

         LEFT JOIN NODESLOT nsl2
                   ON nsl2.SHELFID = nsh2.SHELFID
                       AND nsl2.SLOTINDEX =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE2KEY, '/', 3), '/', -1) AS UNSIGNED)

         LEFT JOIN NODEBOARD nb2
                   ON nb2.SLOTID = nsl2.SLOTID
                       AND nb2.BOARDINDEXONSLOT =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE2KEY, '/', 4), '/', -1) AS UNSIGNED)

         LEFT JOIN NODEINTERFACE ni2
                   ON ni2.NODEBOARDID = nb2.NODEBOARDID
                       AND ni2.INTERFACEINDEX =
                           CAST(SUBSTRING_INDEX(SUBSTRING_INDEX(lrh.INTERFACE2KEY, '/', 5), '/', -1) AS UNSIGNED)

         LEFT JOIN BOARDTYPE bt1 ON bt1.BOARDTYPEID = nb1.BOARDTYPECODE
         LEFT JOIN BOARDTYPE bt2 ON bt2.BOARDTYPEID = nb2.BOARDTYPECODE

         LEFT JOIN TRANSMISSIONLINK tl
                   ON lrh.NODE1ID <> lrh.NODE2ID
                       AND ni1.NODEINTERFACEID IS NOT NULL
                       AND ni2.NODEINTERFACEID IS NOT NULL
                       AND (
                          (tl.NODEINTERFACE1ID = ni1.NODEINTERFACEID
                              AND tl.NODEINTERFACE2ID = ni2.NODEINTERFACEID)
                              OR
                          (tl.NODEINTERFACE1ID = ni2.NODEINTERFACEID
                              AND tl.NODEINTERFACE2ID = ni1.NODEINTERFACEID)
                          );
