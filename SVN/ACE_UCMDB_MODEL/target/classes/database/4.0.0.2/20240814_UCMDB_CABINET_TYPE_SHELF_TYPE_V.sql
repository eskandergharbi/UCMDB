
  CREATE OR REPLACE FORCE EDITIONABLE VIEW UCMDB_SHELF_TYPE_V AS 
  SELECT distinct 

ctst.cabinettypeshelftypeid as cabinet_type_shelf_type_id,
st.shelftypeid as shelf_type_id,
    st.shelftypecode as shelf_type_code,
    st.numberofslot as number_of_slot,
    st.slotStartingIndex as slot_Starting_Index,
    st.shelfcategory as shelf_category,
    st.sizeinru  as size_in_ru,
    st.maximumperequipment as maximum_per_equipment,
    st.caption as caption,
    st.ELEMENT_DESCRIPTION as ELEMENT_DESCRIPTION


from cabinettypeshelftype  ctst

LEFT JOIN shelftype st ON ctst.shelftypeid = st.shelftypeid;

