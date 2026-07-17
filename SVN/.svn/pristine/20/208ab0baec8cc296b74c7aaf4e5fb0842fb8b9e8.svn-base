CREATE OR REPLACE VIEW UCMDB_PROTECTION_BOARD_TYPES_VW AS
SELECT
   st.shelftypeid as shelf_type_id,
   pbt.PROTECTIONBOARDTYPESID as protection_board_types_id,
   bts.boardtypeSlotid as board_type_slot_id,
   bts.slot,
   bts.isDefault as is_default,
   bts.isRemovable as is_removable,
   bts.startingbehind as starting_behind,
   bts.indexonslot as indexonslot
FROM
   shelftype st
LEFT JOIN PROTECTIONBOARDTYPES pbt on st.SHELFTYPEID = pbt.SHELFTYPEID
LEFT JOIN boardtypeSlot bts on bts.boardTypeSlotId = pbt.MAINBOARDTYPESLOTID
and
   bts.boardTypeSlotId = pbt.PROTECTIONBOARDTYPESLOTID
where
   pbt.PROTECTIONBOARDTYPESID is not null;