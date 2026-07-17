 CREATE OR REPLACE  VIEW NODEB_TYPE_VW AS 
  SELECT
        type.nodebtypeid AS type_id,
        type.name AS type_name,
        type.model AS type_model,
        type.maxnbcells,
        type.maxnberlangs,
        type.roletype_container AS role_type_container,
		type.maxNbPsUsersSupp,
		type.maxNbCsUsersSupp,
		type.maxCsDLTrput,
		type.maxCsULTrput,
		type.maxDLTrput,
		type.maxULTrput,
		type.maxPsULTrput,
		type.maxAvailableChannelDownlink,
		type.maxAvailableChannelUplink,
		type.availableCesPerCellinDL,
		type.availableCesPerCellinUL,
		type.maxTrPowerPerCell,
		type.maxRtwpPerCell,
		type.maxTrPower,
		type.NODEBTRANSMISSIONTECHNOLOGY,
        manuf.manufacturerid AS manufacturerid,
        manuf.name     AS manufacturer_name,
        eqmodel.family AS eq_model_family,
        type.dtype,
        type.defaultboardtype as defaultboardtype
    FROM
        nodebtype type

    LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
    LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
    