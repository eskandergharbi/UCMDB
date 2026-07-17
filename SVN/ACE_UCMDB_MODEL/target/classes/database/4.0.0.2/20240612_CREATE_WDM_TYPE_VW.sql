CREATE OR REPLACE VIEW ucmdb_wdm_type_vw AS
    SELECT
        type.wdmtypeid             AS type_id,
        type.name                  AS type_name,
        type.model                 AS type_model,
        manuf.name                 AS manufacturer_name,
        manuf.manufacturerid       AS manufacturerid,
        eqmodel.family             AS eq_model_family,
        type.aggregationcapability AS aggregationcapability
    FROM
        wdmtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;