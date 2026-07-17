CREATE OR REPLACE VIEW TrauBoard_VW AS SELECT
    TrauBoard.*,
    type.name  AS type_name,
    MSC.VersionId,
    nep.name AS net_status_name,
    BSC.name AS bsc_name
     
FROM
    TrauBoard
    LEFT JOIN TrauBoardType  type ON TrauBoard.TRAUBOARDTYPEID = type.TRAUBOARDTYPEID
    LEFT JOIN MSC  ON MSC.MSCID = TrauBoard.MSCID
    LEFT JOIN NepStatus    nep ON nep.id = TrauBoard.net_status
    LEFT JOIN BSC  ON BSC.BSCID = TrauBoard.BSCID;

