CREATE OR REPLACE VIEW PCU_CARD_VW AS SELECT
    pcucard.*,
    pct.name  AS type_name,
    bsc.name     AS bsc_name,
    bsc.versionid,
    bsc.siteid,
    mfs.name     AS mfs_name,
    sgsn.name    AS sgsn_name
   
FROM
    pcucard
     LEFT JOIN pcucardtype      pct ON pcucard.pcucardtypeid = pct.pcucardtypeid
     LEFT JOIN bsc  ON bsc.bscid = pcucard.bscid
     LEFT JOIN mfs  ON mfs.mfsid = pcucard.mfsid
     LEFT JOIN sgsn  ON sgsn.sgsnid = pcucard.sgsnid;
     
     

