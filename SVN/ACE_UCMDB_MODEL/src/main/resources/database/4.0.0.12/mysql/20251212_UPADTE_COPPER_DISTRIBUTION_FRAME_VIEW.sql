CREATE OR REPLACE VIEW copper_distribution_frame_vw AS
    SELECT
        mdf.*,
        s.objectid    AS site_objectid,
        s.name        AS site_name,
        s.latitude AS site_latitude,
        s.longitude AS site_longitude,
        mdft.name     AS mdf_type_name,
        mdft.category AS mdf_type_category,
        nep.name      AS net_status_name,
        mta.name      AS multitechnologyaccess_name,
        mdu.name      AS mdu_name,
        CASE
            WHEN mdf.parenttype = 'MSAN'    THEN
                mta.name
            WHEN mdf.parenttype = 'MDU'     THEN
                mdu.name
            WHEN mdf.parenttype = 'CABINET' THEN
                parent_mdf.name
            ELSE
                ''
        END           AS parentname
    FROM
        mdf
        LEFT JOIN mdf                   parent_mdf ON parent_mdf.mdfid = mdf.parentid
        LEFT JOIN site                  s ON s.siteid = mdf.siteid
        LEFT JOIN mdftype               mdft ON mdft.mdftypeid = mdf.mdftypeid
        LEFT JOIN nepstatus             nep ON nep.id = mdf.net_status
        LEFT JOIN multitechnologyaccess mta ON mta.multitechnologyaccessid = mdf.parentid
                                               AND mdf.parenttype = 'MSAN'
        LEFT JOIN mdu ON mdu.mduid = mdf.parentid
                         AND mdf.parenttype = 'MDU';