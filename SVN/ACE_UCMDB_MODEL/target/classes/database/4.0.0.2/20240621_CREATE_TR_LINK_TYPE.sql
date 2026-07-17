CREATE OR REPLACE VIEW ucmdb_transmissionlinktype_vw AS
    SELECT
        type.trlinktypeid      AS type_id,
        type.name              AS type_name,
        type.model             AS type_model,
        type.capacity          AS type_capacity,
        type.ethtomlppp			AS ethtomlppp,
        type.CONGESTIONTHRESHOLD AS CONGESTIONTHRESHOLD,
        manuf.name             AS manufacturer_name,
        manuf.manufacturerid   AS manufacturerid,
        eqmodel.family         AS eq_model_family,
        dtype                  AS dtype,
        alias                  AS alias,
        transmissiontechnology AS transmissiontechnology,
        linktype               AS linktype,
        maxe1capacity          AS maxe1capacity,
        transmissionmode       AS transmissionmode
        
    FROM
        transmissionlinktype type
        LEFT JOIN manufacturer         manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel       eqmodel ON type.model = eqmodel.modelname;