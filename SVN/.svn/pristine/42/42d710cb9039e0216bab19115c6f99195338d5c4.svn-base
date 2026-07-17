 CREATE OR REPLACE FORCE EDITIONABLE VIEW UCMDB_CABINET_TYPE_SHELF_TYPE_RU_VW  AS
  SELECT Distinct
    ct.cabinettypeid AS cabinet_type_id,
    cts.cabinettypeshelftypeid AS shelf_type_id,
    cts.catalogid AS shelf_type_catalog_id,
    cts.shelftypeid AS shelf_type_id_fk,
    st.shelftypecode AS shelf_type_code,
    st.numberofslot AS number_of_slot,
    st.slotStartingIndex AS slot_Starting_Index,
    st.shelfcategory AS shelf_category,
    st.sizeinru AS size_in_ru,
    st.caption AS caption,
    st.vertical AS vertical,
    st.maximumperequipment as maximum_per_equipment
    
FROM 
    cabinettype ct
LEFT JOIN 
    cabinettypeshelftype cts ON ct.cabinettypeid = cts.cabinettypeid
LEFT JOIN 
    shelftype st ON st.shelftypeid = cts.shelftypeid;