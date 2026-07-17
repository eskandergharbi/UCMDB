  CREATE OR REPLACE FORCE EDITIONABLE VIEW "DEV_OMANTEL"."UCMDB_EQUIPMENTMODEL_VIEW" ("MODELNAME", "DISPLAYNAME", "MANUFACTURERNAME", "NODETYPE", "ISENABLED", "CATALOGID", "INSERTDATE", "CHANGEDATE", "INSERTEDBY", "CHANGEDBY", "EXTERNAL_CODE", "NET_STATUS", "NBCABINET", "STATUS", "CABINETSTARTINGINDEX", "VIEWINSOLDDESIGN", "IF1PLUSXCFG", "EOSUPPORT", "EOSALE", "DESCRIPTION", "EQUIPMENTCLASSLISTENER", "AUTOXPICINCONECTIVESLOT", "SUBNETSTATUS", "FAMILY") AS 
  SELECT 
    "MODELNAME","DISPLAYNAME","MANUFACTURERNAME","NODETYPE","ISENABLED","CATALOGID","INSERTDATE","CHANGEDATE","INSERTEDBY","CHANGEDBY","EXTERNAL_CODE","NET_STATUS","NBCABINET","STATUS","CABINETSTARTINGINDEX","VIEWINSOLDDESIGN","IF1PLUSXCFG","EOSUPPORT","EOSALE","DESCRIPTION","EQUIPMENTCLASSLISTENER","AUTOXPICINCONECTIVESLOT","SUBNETSTATUS","FAMILY"
    FROM
    equipmentmodel;
    
    
  SELECT Distinct
    ct.cabinettypeid  as cabinet_type_id,
    ct.cabinettypecode  as cabinet_type_code ,
    ct.caption  as  CABINET_TYPE_SPACE_CAPTION ,
    ct.height  as  cabinet_type_height,
    ct.width  as cabinet_type_width,
    ct.real_height as REAL_HEIGHT ,
    ct.real_width as  REAL_WIDTH,
    ct.numberRU as cabinet_numberRU,
    ct.spaceabove as  cabinet_type_spaceabove,
    ct.StartRuIndex as cabinet_type_StartRuIndex,
    ct.cabinetverticalorientation  as cabinet_vertical_orientation,
    ct.catalogid as catalog_id,
    cts.spacesid as space_id ,
    cts.xpercentage  as cabinet_type_space_x_percentage ,
    cts.ypercentage as cabinet_type_space_y_percentage,
    cts.widthpercentage  as cabinet_type_space_width_percentage,
    cts.heightpercentage  as cabinet_type_space_height_percentage,
    cts.fromru as cabinet_type_space_from_ru,
    cts.toru  as cabinet_type_space_to_ru,
    ct.space as space

FROM 
    cabinettype ct
LEFT JOIN 
    CabinetTypeSpace cts ON ct.cabinettypeid = cts.cabinettypeid;    
    
    
    