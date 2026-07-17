CREATE OR REPLACE VIEW multitechnologyaccess_vw AS
    SELECT
        multitechnologyaccess.*,
        s.name         AS site_name,
        s.latitude,
        s.longitude,
        type.name      AS type_name,
        type.category  AS type_category,
        nepstatus.name AS nepstatus_name,
        manuf.name     AS manufacturer_name
    FROM
        multitechnologyaccess
        LEFT JOIN site                      s ON s.siteid = multitechnologyaccess.siteid
        LEFT JOIN multitechnologyaccesstype type ON multitechnologyaccess.multitechnologyaccesstypeid = type.multitechnologyaccesstypeid
        LEFT JOIN manufacturer              manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN nepstatus ON nepstatus.id = multitechnologyaccess.net_status;