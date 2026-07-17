CREATE OR REPLACE VIEW SPLICE_MODULES_VW AS SELECT

smodule.*,
s.objectid AS site_objectid,
   s.NAME AS SITE_NAME,
nep.name AS net_status_name,
smodulet.name AS smodule_type

FROM SPLICEMODULE smodule
LEFT JOIN SITE s ON s.siteid=smodule.siteid
LEFT JOIN NEPSTATUS   nep ON nep.id = smodule.net_status
LEFT JOIN SPLICEMODULETYPE smodulet ON smodulet.id = smodule.splicemoduletypeid;