CREATE OR REPLACE VIEW idu_vw AS
    SELECT
        idu.*,
        s.name        AS site_name,
        s.latitude,
        s.longitude,
        s.objectid    AS site_objectid,
        type.name     AS type_name,
        type.category AS type_cateogry,
        manuf.name    AS manufacturer_name,
        nep.name      AS net_status_name,
        NULL          AS type_family,
        type.model    AS type_model
    FROM
        idu
        LEFT JOIN site         s ON s.siteid = idu.siteid
        LEFT JOIN idutype      type ON idu.idutypeid = type.idutypeid
        LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN nepstatus    nep ON nep.id = idu.net_status;