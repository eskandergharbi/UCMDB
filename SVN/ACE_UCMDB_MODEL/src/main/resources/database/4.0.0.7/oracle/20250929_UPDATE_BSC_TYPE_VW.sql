 CREATE OR REPLACE VIEW BSC_TYPE_VW  AS 
  SELECT
        type.bsctypeid       AS type_id,
        type.name            AS type_name,
        type.model           AS type_model,
        manuf.manufacturerid AS manufacturerid,
        manuf.name           AS manufacturer_name,
        eqmodel.family       AS eq_model_family,
        type.dtype,
		type.maxnbcsuserssupp,
		type.maxnbpsuserssupp,
		type.maxthroughput,
		type.maxnbassignedpdch4eachpcucard,
		type.maxnbpcucards,
		type.maxnbbts,
		type.maxnbe1,
		type.maxnbstm,
		type.maxnbeth,
		type.maxnbabisports,
		type.maxnbatercsports,
		type.maxnbaterpsgbports,
		type.maxnblapd16kbpschannels,
		type.maxuplinkthroughput,
		type.nbcells,
		type.maxnberlangs,
		type.maxnbtrx,
		type.gbpstrafficaggsupported,
        type.roletype_container,
        type.defaultboardtype as defaultboardtype
    FROM
        bsctype        type
        LEFT JOIN manufacturer   manuf ON type.manufacturerid = manuf.manufacturerid
        LEFT JOIN equipmentmodel eqmodel ON type.model = eqmodel.modelname;