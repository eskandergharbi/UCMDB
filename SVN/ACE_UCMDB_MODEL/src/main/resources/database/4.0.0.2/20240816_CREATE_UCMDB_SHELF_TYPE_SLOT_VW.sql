CREATE OR REPLACE FORCE EDITIONABLE VIEW UCMDB_SHELF_TYPE_SLOT_VW AS
SELECT 
st.shelftypeid as shelf_type_id,
sts.SHELFTYPESLOTID as shelf_type_slot_id,
sts.slot,
sts.indexonslot as index_on_slot,
sts.rearshelf as rear_shelf,
sts.XPercentage as x_percentage,
sts.YPercentage as y_percentage,
sts.widthPercentage as width_percentage,
sts.heightPercentage as height_percentage
FROM shelftype st 

LEFT JOIN SHELFTYPESLOT sts ON st.shelftypeid = sts.SHELFTYPEID;