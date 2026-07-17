CREATE OR REPLACE VIEW ucmdb_physical_configuration_equipment_model_cabinet_type_view AS
SELECT 
 	emc.cabinettypeid || '_' || emc.equipmentmodelid || '_' || emc.catalogid AS id,
	em.nodeType,
    em.isEnabled,
    em.displayName,
    em.nbCabinet,
    em.status,
    em.cabinetStartingIndex,
    emc.catalogid,
    em.ModelName AS equipmentmodelid,
    emc.cabinettypeid,
    ct.cabinettypecode,
    ct.caption,
    ct.norm,
    ct.height,
    ct.width,
    ct.real_height,
    ct.real_width,
    ct.depth,
    ct.numberRU,
    ct.space,
    ct.spaceabove,
    ct.StartRuIndex,
    ct.cabinetVerticalOrientation,
    ct.PART_NUMBER,
    ct.manufacturerid

FROM equipmentmodel em 
LEFT JOIN equipmentmodelcabinettype emc  ON em.ModelName =emc.equipmentmodelid 
LEFT JOIN cabinettype ct ON emc.cabinettypeid = ct.cabinettypeid;
