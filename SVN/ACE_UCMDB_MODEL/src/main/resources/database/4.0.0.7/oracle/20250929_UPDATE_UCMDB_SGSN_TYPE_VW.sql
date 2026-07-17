CREATE OR REPLACE VIEW UCMDB_SGSN_TYPE_VW AS 
  SELECT
       	type.sgsntypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.maxThroughput,
		type.maxNbOfBscs,
		type.maxNbOfRncs,
		type.maxAttachedSubscribers,
		type.maxPagCapacity,
		type.maxNb2gCells,
		type.maxNbTrxs,
		type.maxNb2gPsSubscribers,
		type.maxNb2gThroughput,
		type.maxNbBcchSdcch,
		type.maxNbAssignedPdch,
		type.maxNb3gCells,
		type.maxNb3gPsSubscribers,
		type.maxNb3gThroughput,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype
    FROM
        sgsntype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        