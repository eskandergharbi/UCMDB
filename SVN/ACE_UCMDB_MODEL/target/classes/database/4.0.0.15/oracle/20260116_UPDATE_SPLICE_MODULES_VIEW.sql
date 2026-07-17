CREATE OR REPLACE VIEW SPLICE_MODULES_VW AS SELECT

smodule.*,
s.objectid AS site_objectid,
   s.NAME AS SITE_NAME,
nep.name AS net_status_name,
smodulet.name AS smodule_type

FROM splicemodule smodule
LEFT JOIN site s ON s.siteid=smodule.siteid
LEFT JOIN nepstatus   nep ON nep.id = smodule.net_status
LEFT JOIN splicemoduletype smodulet ON smodulet.id = smodule.splicemoduletypeid;