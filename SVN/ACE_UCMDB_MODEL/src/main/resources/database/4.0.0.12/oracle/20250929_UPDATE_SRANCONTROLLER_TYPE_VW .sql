  CREATE OR REPLACE  VIEW SRANCONTROLLER_TYPE_VW AS 
  SELECT
       type.SRANTYPEID as type_id,
        type.name      AS type_name,
        type.MODEL     AS type_model,
        manuf.manufacturerid AS manufacturerid,
        manuf.name     AS manufacturer_name,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype
    FROM
        SRANCONTROLLERtype    type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        