CREATE OR REPLACE VIEW capacity_planning_info_vw AS

SELECT
    idu.objectid AS objectid,
    'Idu' AS type,
    idu.maxe1vc12crossconnection,
    idu.maxvc3crossconnection,
    idu.maxvc4crossconnection,
    idu.maxmbpsswitching,
    idu.versionid,
    nep.name AS net_status
FROM
    idu
    LEFT JOIN NepStatus nep ON nep.id = idu.net_status

UNION ALL

SELECT
    r.objectid AS objectid,
    'Router' AS type,
    r.maxe1vc12crossconnection,
    r.maxvc3crossconnection,
    r.maxvc4crossconnection,
    r.maxmbpsswitching,
    r.versionid,
    nep.name AS net_status
FROM
    router r
    LEFT JOIN NepStatus nep ON nep.id = r.net_status

UNION ALL

SELECT
    atm.objectid AS objectid,
    'AtmSwitch' AS type,
    atm.maxe1vc12crossconnection,
    atm.maxvc3crossconnection,
    atm.maxvc4crossconnection,
    atm.maxmbpsswitching,
    atm.versionid,
    nep.name AS net_status
FROM
    atmswitch atm
    LEFT JOIN NepStatus nep ON nep.id = atm.net_status

UNION ALL

SELECT
    ethernet.objectid AS objectid,
    'EthernetSwitch' AS type,
    ethernet.maxe1vc12crossconnection,
    ethernet.maxvc3crossconnection,
    ethernet.maxvc4crossconnection,
    ethernet.maxmbpsswitching,
    ethernet.versionid,
    nep.name AS net_status
FROM
    ethernetswitch ethernet
    LEFT JOIN NepStatus nep ON nep.id = ethernet.net_status

UNION ALL

SELECT
    wdm.objectid AS objectid,
    'Wdm' AS type,
    wdm.maxe1vc12crossconnection,
    wdm.maxvc3crossconnection,
    wdm.maxvc4crossconnection,
    wdm.maxmbpsswitching,
    wdm.versionid,
    nep.name AS net_status
FROM
    wdm
    LEFT JOIN NepStatus nep ON nep.id = wdm.net_status;
