CREATE OR REPLACE VIEW ROUTER_VW AS SELECT
    router.*,
    s.name     AS site_name,
    s.objectid     AS site_objectid,
    s.latitude,
    s.longitude,
    type.name  AS type_name,
    type.CATEGORY,
    manuf.name AS manufacturer_name,
    NepStatus.name AS NepStatus_name,
    type.model     AS type_model
FROM
    router
    LEFT JOIN site         s ON s.siteid = router.siteid
    LEFT JOIN routertype      type ON router.routertypeid = type.routertypeid
    LEFT JOIN manufacturer manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN nepStatus    ON NepStatus.id = Router.Net_Status;
