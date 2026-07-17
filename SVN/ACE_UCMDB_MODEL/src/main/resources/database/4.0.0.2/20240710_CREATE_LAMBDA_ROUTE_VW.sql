CREATE OR REPLACE VIEW ucmdb_lambdaroute_vw AS
    SELECT
        lr.*,
        link.name as link_name,
        lrh.ISHOPDEFECTED ,
        lrh.lambdaDirection , 
        ni1.RealPortName AS nodeinterface1,
        ni2.RealPortName AS nodeinterface2,
        src_node.name AS node_1_name,
        end_node.name AS node_2_name,
        src_node.site_name AS start_site_name,
        end_node.site_name AS end_site_name,
        to_char(link_ni1.hop_link) as hop_link
    FROM
        lambdaroute lr
        INNER JOIN lambdaroutehop lrh ON lrh.lambdarouteid = lr.id
        LEFT JOIN ne_view src_node ON src_node.node_id = lrh.node1id
        LEFT JOIN ne_view end_node ON end_node.node_id = lrh.node2id
        LEFT JOIN ucmdb_port_vw ni1 ON ni1.node_id = lrh.node1id AND ni1.interfacename = lrh.INTERFACE1KEY
        LEFT JOIN ucmdb_port_vw ni2 ON ni2.node_id = lrh.node2id AND ni2.interfacename = lrh.INTERFACE2KEY
        LEFT JOIN (
            SELECT
                ni1.node_id,
                TRIM(REGEXP_SUBSTR(ni1.tr_link_id, '[^:]+', 1, LEVEL)) AS hop_link,
                LEVEL AS lvl
            FROM
                ucmdb_port_vw ni1
            CONNECT BY
                PRIOR ni1.node_id = ni1.node_id
                AND PRIOR DBMS_RANDOM.VALUE IS NOT NULL
                AND LEVEL <= LENGTH(REGEXP_REPLACE(ni1.tr_link_id, '[^:]+')) + 1
        ) link_ni1 ON ni1.node_id = link_ni1.node_id
        LEFT JOIN transmissionlink link ON link_ni1.hop_link = link.trlinkid
    ORDER BY
        lr.id, link_ni1.hop_link;
 
        
              
CREATE OR REPLACE VIEW ucmdb_lambda_vw AS
    SELECT
        l.*,
        l.lambda      AS lambda_index,
        src_wdm.name  AS start_node_name,
        dest_wdm.name AS end_node_name
    FROM
             lambdaroute l
        INNER JOIN wdm src_wdm ON l.startnodeid = src_wdm.wdmid
        INNER JOIN wdm dest_wdm ON l.endnodeid = dest_wdm.wdmid;