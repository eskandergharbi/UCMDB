CREATE OR REPLACE VIEW ucmdb_local_interface_vw AS
    SELECT
        nodeinterface.nodeinterfaceid,
        CASE
            WHEN nodeinterface.realportname IS NOT NULL THEN
                nodeinterface.realportname
            ELSE
                nodeinterface.interfacetype
                || cab.cabinetindex
                || '/'
                || nodeshelf.shelfindex
                || '/'
                || nodeslot.slotindex
                || '/'
                || nb.boardindexonslot
                || '/'
                || nodeinterface.interfaceindex
        END               AS port_caption,
        ne_view.versionid AS version_id,
        ne_view.node_id AS node_id
    FROM
             nodeinterface
        INNER JOIN nodeboard   nb ON nb.nodeboardid = nodeinterface.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
    UNION
    SELECT
        nodeinterface.nodeinterfaceid,
        nodeinterface.interfacename AS port_caption,
        ne_view.versionid           AS version_id,
        ne_view.node_id AS node_id
    FROM
             nodeinterface
        INNER JOIN ne_view ON ne_view.node_id = nodeinterface.nodeid
        
        
    UNION
    SELECT
    		subinterface.nodeinterfaceid,
    		subinterface.name AS port_caption,
    		ne_view.versionid AS version_id,
    		 ne_view.node_id AS node_id
    		
    FROM subinterface
    	INNER JOIN nodeinterface ON nodeinterface.nodeinterfaceid = subinterface.nodeinterfaceid
    	 INNER JOIN nodeboard   nb ON nb.nodeboardid = nodeinterface.nodeboardid
        INNER JOIN nodeslot ON nodeslot.slotid = nb.slotid
        INNER JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        INNER JOIN nodecabinet cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid;
    		