
	CREATE OR REPLACE VIEW VCSTATUS_VW AS 
SELECT
    transmissionlink.trlinkid,
    transmissionlink.Objectid,
    transmissionlink.e1capacity,
    transmissionlink.name || ' - ' || transmissionlink.Objectid AS Linkname,
    ne1.versionid as versionid,
    CASE 
        WHEN ne1.siteid = lxlink.site1id THEN
            CASE 
                WHEN lxlink.site1id IS NOT NULL THEN site1.objectid
                ELSE ne1.site_objectid
            END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN site2.objectid
                ELSE ne2.site_objectid
            END
    END AS fromsite,
        CASE 
        WHEN ne1.siteid = lxlink.site1id THEN
            CASE 
                WHEN lxlink.site2id IS NOT NULL THEN site2.objectid
                ELSE ne2.site_objectid
            END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN site1.objectid
                ELSE ne1.site_objectid
            END
    END AS tosite,
    ne1.name AS node1name,
    ne2.name AS node2name,   
    ni1.interfacename as interface1,
    ni2.interfacename as interface2,
    CASE 
        WHEN ne1.siteid = lxlink.site1id THEN
            CASE 
                WHEN lxlink.site1id IS NOT NULL THEN site1_zone.object_id
                ELSE ne1.ZONE_OBJECTID
            END
        ELSE
            CASE
                WHEN lxlink.site2id IS NOT NULL THEN  site2_zone.object_id
                ELSE ne2.ZONE_OBJECTID
            END
    END AS fromzone,
    CASE 
        WHEN ne1.siteid = lxlink.site1id THEN
            CASE 
                WHEN lxlink.site2id IS NOT NULL THEN site2_zone.object_id
                ELSE ne2.ZONE_OBJECTID
            END
        ELSE
            CASE
                WHEN lxlink.site1id IS NOT NULL THEN  site1_zone.object_id
                ELSE ne1.ZONE_OBJECTID
            END
    END AS tozone,
    type.name AS typename,
    type.MaxE1Capacity AS MaxE1Capacity
    
    
FROM
    transmissionlink
LEFT JOIN
    NE_VIEW ne1 ON transmissionlink.node1id = ne1.node_id
LEFT JOIN
    NE_VIEW ne2 ON transmissionlink.node2id = ne2.node_id
LEFT JOIN 
    nodeinterface ni1 ON transmissionlink.nodeinterface1id = ni1.nodeinterfaceid
LEFT JOIN 
    nodeinterface ni2 ON transmissionlink.nodeinterface2id = ni2.nodeinterfaceid
LEFT JOIN 
    LEVELXLINK lxlink on  transmissionlink.lxlinkid=lxlink.lxlinkid 
LEFT JOIN 
    SITE site1 on site1.siteid=lxlink.site1id
LEFT JOIN 
    SITE site2 on site2.siteid=lxlink.site2id
LEFT JOIN 
    transmissionlinktype type ON transmissionlink.Linktypeid = type.TRLINKTYPEID
LEFT JOIN
    Zone site1_zone ON site1_zone.zone_id = site1.zone_id
LEFT JOIN 
    Zone site2_zone ON site2_zone.zone_id = site2.zone_id
    WHERE type.trlinktypeid IS NOT NULL AND type.transmissionmode IS NOT NULL AND type.transmissiontechnology = 1;