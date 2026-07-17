CREATE OR REPLACE FORCE EDITIONABLE VIEW ucmdb_equipment_model_details_v AS
    SELECT
        em.modelname                    AS equipmentmodelid,
        em.displayname                  AS equipmentmodelname,  -- Assuming there's a 'name' column in EquipmentModel
        em.catalogid                    AS catalogid,
        em.manufacturername             AS manufacturername,
        em.nodetype                     AS nodetype,
        em.isenabled                    AS isenabled,
        em.nbcabinet                    AS nbcabinet,
        em.status                       AS status,
        em.equipmentclasslistener       AS equipmentclasslistener,
        em.cabinetstartingindex         AS cabinetstartingindex,
        em.viewinsolddesign             AS viewinolddesign,
        em.if1plusxcfg                  AS if1plusxcfg,
        em.eosupport                    AS eosupport,
        em.eosale                       AS eosale,
        em.description                  AS description,
        em.autoxpicinconectiveslot      AS autoxpicinconectiveslot,
        em.family                       AS family,
        emc.equipmentmodelcabinettypeid AS equipmentmodelcabinettypeid,
        emc.cabinettypeid               AS cabinettypeid
    FROM
        equipmentmodel            em
        LEFT JOIN equipmentmodelcabinettype emc ON em.modelname = emc.equipmentmodelid;