CREATE OR REPLACE VIEW MDU_VW AS
SELECT
    mdu.*,
    s.objectid AS site_objectid,
    s.name AS site_name,
    s.exc_code AS site_exc_code,
    mdut.name  AS mdu_type_name,
    nep.name AS net_status_name,
    mta.name AS multitechnologyaccess_name,
    s.latitude,
    s.longitude

FROM mdu
    LEFT JOIN site s ON s.siteid = mdu.siteid
    LEFT JOIN mdutype mdut ON mdut.mdutypeid = mdu.mdutypeid
    LEFT JOIN nepstatus nep ON nep.id = mdu.net_status
    LEFT JOIN multitechnologyaccess mta ON mta.siteid=s.siteid;