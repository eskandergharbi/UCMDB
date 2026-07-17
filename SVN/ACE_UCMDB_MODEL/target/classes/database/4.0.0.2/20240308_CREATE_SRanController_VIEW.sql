CREATE OR REPLACE VIEW SRanController_VW AS SELECT
    SRanController.*,
    s.name     AS site_name,
    s.latitude,
    type.name  AS type_name,
    s.longitude,
    s.objectid AS site_objectid,
    nep.name AS net_status_name
    
FROM
    SRanController
    LEFT JOIN SRanControllertype      type ON SRanController.SRANTYPEID = type.SRANTYPEID
    LEFT JOIN site s ON s.siteid = SRanController.siteid
    LEFT JOIN NepStatus    nep ON nep.id = SRanController.net_status;
