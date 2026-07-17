CREATE OR REPLACE VIEW smartextension_vw AS
    SELECT
        smartextension.*,
        s.name     AS site_name,
        s.latitude,
        s.longitude,
        s.objectid AS site_objectid,
        type.name  AS type_name,
        manuf.name AS manufacturer_name,
        nep.name   AS net_status_name
    FROM
        smartextension
        LEFT JOIN site               s ON s.siteid = smartextension.siteid
        LEFT JOIN smartextensiontype type ON smartextension.smartextensiontypeid = type.smartextensiontypeid
        LEFT JOIN manufacturer       manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN nepstatus          nep ON nep.id = smartextension.net_status;