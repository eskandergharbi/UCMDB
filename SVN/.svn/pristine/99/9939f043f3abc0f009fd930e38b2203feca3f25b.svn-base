 
    CREATE OR REPLACE   VIEW UCMDB_MSC_TYPE_VW AS 
  SELECT
       	type.msctypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.defaultboardtype as defaultboardtype,
        type.transmissionStandard,
		type.maxErlangs,
		type.maxSubscribers,
		type.maxBscs,
		type.maxRncs,
		type.maxPagingCap,
		type.mscBhca,
		type.max2GErlangs,
		type.max2GCells,
		type.max2GSubscribers,
		type.maxBcchSdcch,
		type.maxTrxs,
		type.max2GErlangs4EachLocArea,
		type.max2GCells4EachLocArea,
		type.max2GSubscribers4EachLocArea,
		type.maxBcchSdcch4EachLocArea,
		type.maxTrxs4EachLocArea,
		type.max3GErlangs,
		type.max3GCells,
		type.max3GSubscribers,
		type.max3GErlangs4EachLocArea,
		type.max3GCells4EachLocArea,
		type.max3GSubscribers4EachLocArea,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        msctype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        