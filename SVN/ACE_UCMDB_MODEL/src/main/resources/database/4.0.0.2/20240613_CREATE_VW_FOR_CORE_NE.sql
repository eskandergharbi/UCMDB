 CREATE OR REPLACE VIEW ucmdb_coreelement_type_vw AS
    SELECT
       	type.coreelementtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        coreelementtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_sgsn_type_vw AS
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
        eqmodel.family AS eq_model_family
    FROM
        sgsntype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_mss_type_vw AS
    SELECT
       	type.msstypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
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
        
 CREATE OR REPLACE VIEW ucmdb_ggsn_type_vw AS
    SELECT
       	type.ggsntypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family,
        type.MaxNbThroughput as MaxNbThroughput
    FROM
        ggsntype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
        
 CREATE OR REPLACE VIEW ucmdb_sgw_type_vw AS
    SELECT
       	type.sgwtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        sgwtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
CREATE OR REPLACE VIEW ucmdb_hss_type_vw AS
    SELECT
       	type.hsstypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.transmissionStandard,
        type.maxNbSubscribers,
        type.model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        hsstype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_hlr_type_vw AS
    SELECT
       	type.hlrtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        hlrtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_pgw_type_vw AS
    SELECT
       	type.pgwtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        pgwtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_msc_type_vw AS
    SELECT
       	type.msctypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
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
        
 CREATE OR REPLACE VIEW ucmdb_mgw_type_vw AS
    SELECT
       	type.mgwtypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        mgwtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_mme_type_vw AS
    SELECT
       	type.mmetypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        type.maxNbCells,
		type.maxNbErlangs,
		type.maxNbeNodeBs,
		type.transmissionStandard,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        mmetype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_mfs_type_vw AS
    SELECT
       	type.mfstypeid as type_id,
        type.name      AS type_name,
        NULL     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        NULL AS eq_model_family
    FROM
        mfstype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;
        
        
CREATE OR REPLACE VIEW ucmdb_trau_type_vw AS
    SELECT
       	type.trautypeid as type_id,
        type.name      AS type_name,
        type.trau_type_model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        trautype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.trau_type_model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW ucmdb_trau_board_type_vw AS
    SELECT
       	type.trauboardtypeid as type_id,
        type.name      AS type_name,
        NULL     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        NULL AS eq_model_family
    FROM
        trauboardtype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid;
        
 CREATE OR REPLACE VIEW ucmdb_ipclk_type_vw AS
    SELECT
       	type.ipclkTypeid as type_id,
        type.name      AS type_name,
        type.model     AS type_model,
        manuf.name     AS manufacturer_name,
        manuf.manufacturerid AS manufacturerid,
        eqmodel.family AS eq_model_family
    FROM
        ipclkType        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;
        
 CREATE OR REPLACE VIEW SRANCONTROLLER_TYPE_VW AS
    SELECT
       type.SRANTYPEID as type_id,
        type.name      AS type_name,
        type.MODEL     AS type_model,
        manuf.manufacturerid AS manufacturerid,
        manuf.name     AS manufacturer_name,
        eqmodel.family AS eq_model_family
    FROM
        SRANCONTROLLERtype    type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname ;