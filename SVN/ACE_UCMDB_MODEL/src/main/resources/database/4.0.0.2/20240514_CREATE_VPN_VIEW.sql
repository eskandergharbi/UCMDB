CREATE OR REPLACE VIEW ucmdb_vpn_vw AS
    SELECT
        vpn.vpnid         AS vpnid,
        vpn.name          AS vpnname,
        vpn.technology    AS technology,
        vpn.versionid     AS versionid,
        vpn.description,
        vpn.type,
        CASE
            WHEN vpn.zone IS NULL THEN
                ''
            WHEN coalesce(vpn.zone, '') <> '' THEN
                vpn.zone
            ELSE
                vpn.zone
        END               AS zone,
        vpn.rd            AS rd,
        vpn.rtimport      AS rtimport,
        vpn.rtexport      AS rtexport,
        vpn.l2vpntype,
        vpn.insertdate,
        vpn.changedate,
        vpn.insertedby,
        vpn.changedby,
        vpn.net_status,
        vpn.subnetstatus,
        vpn.external_code,
        vpn.assignedby,
        vpn.vpnrangeid,
        vpn.vrfstatus,
        vpn.owner,
        vpn.vpn_range,
        vpn.defaultoffset,
        vpn.multihomingpreference,
        vpn.vpnmode,
        vpn.vpncolor,
        vpn.vpncos,
        vpn.vpndomain,
        vpn.applylabel,
        vpn.commandline,
        vpn.ceid          AS ceid,
        vpn.vsiid         AS vsiid,
        vpn.peeripaddress AS peer,
        vpn.signalingprotocol
    FROM
        vpn;