CREATE OR REPLACE VIEW UCMDB_RANBS_VW AS SELECT DISTINCT
    
	rbn.ranbsid,
	rbn.name,
	rbn.elementnodeid,
	rbn.insertdate,
	rbn.subnetstatus,
	rbn.changedate,
	rbn.versionid,
	rbn.objectid,
	rbn.net_status,
	rbn.external_code,
	rbn.softwareversion,
	rbn.provisioneddate,
	rbn.insertedby,
	rbn.changedby,
	rbn.technologysupported,
	rbn.additionalinformation,
	rbn.siteid  as site_id,
    s.name     AS site_name,
    s.latitude,
    s.longitude,
    s.objectid AS site_objectid,
    type.name  AS type_name,
    type.RANBSTYPEID  AS RANBSTYPEID,
    nep.name AS net_status_name,
    manufacturer.name  AS MANUFACTUER_NAME
    
FROM
    RanBsNode rbn
    LEFT JOIN site         s ON s.siteid = rbn.siteid
    LEFT JOIN RanBsNodetype      type ON rbn.RANBSTYPEID = type.RANBSTYPEID
    LEFT JOIN manufacturer            ON type.manufacturerid = manufacturer.manufacturerid
    LEFT JOIN NepStatus    nep ON nep.id = rbn.net_status;