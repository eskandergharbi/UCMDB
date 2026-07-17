CREATE OR REPLACE VIEW UCMDB_PHYSICAL_CONFIGURATION_SHELF_TYPE_VIEW AS 
  SELECT 
 	st.shelftypeid || '_' || ctst.cabinettypeid  || '_' || ctstru.SHELFTYPERUID AS id,
 	st.shelftypeid ,
 	st.shelftypecode,
 	st.numberofslot,
 	st.slotStartingIndex,
 	st.sizeinru,
 	st.maximumperequipment,
 	st.caption,
 	st.vertical,
 	ctst.cabinettypeshelftypeid,
 	ctst.cabinettypeid,
 	ctstru.SHELFTYPERUID,
 	ctstru.ISDEFAULT,
 	ctstru.ISREMOVABLE,
 	ctstru.FROMRU,
 	ctstru.TORU,
    st.childtype
from shelftype st
left join cabinettypeshelftype ctst on st.shelftypeid=ctst.shelftypeid
left join CABINETTYPESHELFTYPERU ctstru on ctstru.CABINETTYPESHELFTYPEID=ctst.cabinettypeshelftypeid;


