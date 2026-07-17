CREATE OR REPLACE VIEW ucmdb_lambdaroute_vw AS
    SELECT
        lr.*,
        lrh.ISHOPDEFECTED ,
        lrh.lambdaDirection , 
        ni1.RealPortName AS nodeinterface1,
        ni2.RealPortName AS nodeinterface2,
        src_node.name AS node_1_name,
        end_node.name AS node_2_name,
        src_node.site_name AS start_site_name,
        end_node.site_name AS end_site_name
    FROM
        lambdaroute lr
        INNER JOIN lambdaroutehop lrh ON lrh.lambdarouteid = lr.id
        INNER JOIN wdm_vw src_node ON src_node.wdmid = lrh.node1id
        INNER JOIN wdm_vw end_node ON end_node.wdmid = lrh.node2id
        LEFT JOIN ucmdb_port_vw ni1 ON ni1.node_id = lrh.node1id AND ni1.interfacename = lrh.INTERFACE1KEY
        LEFT JOIN ucmdb_port_vw ni2 ON ni2.node_id = lrh.node2id AND ni2.interfacename = lrh.INTERFACE2KEY
    
    ORDER BY
        lr.id;