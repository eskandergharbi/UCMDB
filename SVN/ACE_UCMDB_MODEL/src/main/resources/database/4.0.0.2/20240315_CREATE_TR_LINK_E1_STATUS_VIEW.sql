CREATE OR REPLACE VIEW E1STATUS_VW AS 
SELECT 
    transmissionlink.trlinkid,
    transmissionlink.Objectid,
    transmissionlink.name,
    ne.versionid as versionid,
    COUNT(DISTINCT CASE WHEN tu.OPERATIONALSTATUS = 3 THEN tu.TRAFFICID END) AS DEFECTED,
    COUNT(DISTINCT CASE WHEN tu.OPERATIONALSTATUS = 2 THEN tu.TRAFFICID END) AS RESERVED,
    COUNT(DISTINCT CASE WHEN tu.OPERATIONALSTATUS = 1 THEN tu.TRAFFICID END) AS CONVERTEDTOLAN
FROM
    transmissionlink
LEFT JOIN
    NE_VIEW ne ON transmissionlink.node1id = ne.node_id
LEFT JOIN 
    TrafficUnit tu ON transmissionlink.TRLINKID = tu.TRLINKID 
WHERE 
    ne.versionid IS NOT NULL 
GROUP BY 
    transmissionlink.name, ne.versionid,transmissionlink.trlinkid,transmissionlink.Objectid;
