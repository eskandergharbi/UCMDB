CREATE OR REPLACE VIEW used_vlan_view AS 
	 SELECT 
	    ni.interfacename AS interfacename,
        ne_view.node_id AS node_id,
	    site.name AS site_name,
	    ni.versionid AS versionId,
	    ni.vlanId as vlan_id,
	    ne_view.node_Type as node_Type,
	    'Used' as used_vlan
        
	FROM nodeInterface ni
		
		LEFT JOIN ne_view ON ni.nodeid = ne_view.node_id
		LEFT JOIN site ON site.siteid = ne_view.siteid

WHERE ne_view.siteid IS NOT NULL and ni.vlanid is not null

UNION

	SELECT 
	    si.name AS interfacename,
        ne_view.node_id AS node_id,
	    site.name AS site_name,
	    nodeInterface.versionid AS versionId,
	    si.vlanId as vlan_id,
	    ne_view.node_Type as node_Type,
        'Used' as used_vlan
    
	FROM SubInterface si

		LEFT JOIN nodeInterface ON si.nodeInterfaceid = nodeInterface.nodeInterfaceid
		LEFT JOIN ne_view ON nodeInterface.nodeid = ne_view.node_id
		LEFT JOIN site ON site.siteid = ne_view.siteid


WHERE ne_view.siteid IS NOT NULL and si.vlanid is not null

UNION

SELECT 
    ni.interfacename AS interfacename,
    s.nodeid AS node_id,
    site.name AS site_name,
    ni.versionid AS versionId,
    ni.vlanid as vlanId,
    ne.node_Type as node_Type,
    'Used' as used_vlan
     
FROM nodeInterface ni
INNER JOIN nodeboard b ON ni.nodeboardid = b.nodeboardid
INNER JOIN nodeslot s ON s.slotid = b.slotid
INNER JOIN ne_view ne ON ni.nodeid = ne.node_id
LEFT JOIN site ON site.siteid = ne.node_id
WHERE ni.vlanid IS NOT NULL;
