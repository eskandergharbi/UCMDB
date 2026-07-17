
 CREATE OR REPLACE VIEW RNC_TYPE_VW AS 
  SELECT
        type.rnctypeid          AS type_id,
        type.name               AS type_name,
        type.rnctypemodel       AS type_model,
        type.roletype_container AS role_type_container,
        type.maxnbcells,
        type.maxnberlangs,
        type.maxnbnodebs,
        type.maxnbsimusers,
        type.maxcsdltrput,
        type.maxpsdltrput,
        type.maxdltrput,
        type.maxcsultrput,
        type.maxpsultrput,
        type.maxultrput,
        type.maxiubtrputperlicense,
        type.maxiubtrputperes,
        type.maxiubtrputperms,
        type.availablechdownlink,
        type.availablechuplink,
        manuf.manufacturerid    AS manufacturerid,
        manuf.name              AS manufacturer_name,
        eqmodel.family          AS eq_model_family,
        type.dtype,
        type.defaultboardtype as defaultboardtype
    FROM
        rnctype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.rnctypemodel = eqmodel.modelname;