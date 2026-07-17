CREATE OR REPLACE VIEW OLT_SUBSCRIBER_VW AS SELECT DISTINCT

mta.*,
s.objectid AS site_objectid,
ni.interfacetype,
ni.realportname

FROM multitechnologyaccess mta
LEFT JOIN site s ON s.siteid = mta.siteid
LEFT JOIN nodeinterface ni ON ni.nodeid = mta.multitechnologyaccessid;