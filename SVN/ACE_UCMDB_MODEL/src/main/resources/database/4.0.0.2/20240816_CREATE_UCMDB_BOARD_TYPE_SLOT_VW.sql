CREATE OR REPLACE FORCE EDITIONABLE VIEW "DEV_OMANTEL"."UCMDB_BOARD_TYPE_SLOT_VW" AS
SELECT 
stbt.shelftypeboardtypeid || '_' ||  stbt.boardtypeid || '_' ||  stbt.shelftypeid  AS id,
stbt.shelftypeid as shelf_type_id,
stbt.boardtypeid as board_type_id,
stbt.shelftypeboardtypeid as shelf_type_board_type_id,
bts.slot ,
bts.isDefault as is_default,
bts.isRemovable as is_removable,
bts.startingbehind as starting_behind,
bts.indexonslot  as indexonslot

FROM  boardtypeSlot bts

LEFT JOIN shelftypeboardtype stbt ON bts.shelftypeboardtypeid = stbt.shelftypeboardtypeid;