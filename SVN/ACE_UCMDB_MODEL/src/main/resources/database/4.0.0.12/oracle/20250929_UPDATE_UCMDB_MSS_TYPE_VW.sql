     CREATE OR REPLACE  VIEW UCMDB_MSS_TYPE_VW AS 
  SELECT
       	type.msstypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.defaultboardtype as defaultboardtype,
        type.maxSubscribers,
		type.maxBscs,
		type.maxRncs,
		type.maxPagingCap,
		type.maxSignalingCards,
		type.maxInterfaceCards,
		type.maxE1PerBoard,
		type.maxStmPerBoard,
		type.maxSignalLinksPerBoard,
		type.mssBhCa,
		type.max2GErlangs,
		type.max2GCells,
		type.max2GSubscribers,
		type.maxBcChSDcCh,
		type.maxTrxs,
		type.max2GErlangs4EachLocarea,
		type.max2GCells4EachLocarea,
		type.max2GSubscribers4EachLocarea,
		type.maxBcChsDcch4EachLocarea,
		type.maxTrxs4EachLocarea,
		type.max3GErlangs,
		type.max3GCells,
		type.max3GSubscribers,
		type.max3GErlangs4EachLocarea,
		type.max3GCells4EachLocarea,
		type.max3GSubscribers4EachLocarea,
		type.maxErlangs,
		type.maxLinksInterfaceBoard,
		type.maxLinksSignalingBoard
        
        
    FROM
        msstype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        