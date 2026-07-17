CREATE OR REPLACE VIEW UCMDB_MOTHER_BOARD_TYPE_BOARD_TYPE_VW AS
SELECT 
mbtbt.MOTHERBOARDTYPEBOARDTYPEID || '_' ||  bt.boardtypeid AS id,
mbtbt.MOTHERBOARDTYPEBOARDTYPEID AS MotherBoardTypeBoardTypeId,
bt.boardtypeid as board_type_id,
bt.boardtypecode as board_type_code,
bt.description as description,
bt.nodeType as node_type,
bt.displaydescription as display_description,
bt.startingIndex as starting_index,
bt.height as height,
bt.width as width

FROM 
    MOTHERBOARDTYPEBOARDTYPE mbtbt
LEFT JOIN 
    boardtype bt 
ON 
    mbtbt.BoardTypeId = bt.boardtypeid or mbtbt.MotherBoardTypeId = bt.boardtypeid
