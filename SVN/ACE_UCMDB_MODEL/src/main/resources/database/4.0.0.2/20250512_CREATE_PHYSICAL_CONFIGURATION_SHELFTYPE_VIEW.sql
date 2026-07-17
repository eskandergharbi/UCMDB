CREATE OR REPLACE VIEW ucmdb_physical_configuration_shelf_type_view AS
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
 	ctstru.TORU
	
from shelftype st
left join cabinettypeshelftype ctst on st.shelftypeid=ctst.shelftypeid
left join CABINETTYPESHELFTYPERU ctstru on ctstru.CABINETTYPESHELFTYPEID=ctst.cabinettypeshelftypeid;