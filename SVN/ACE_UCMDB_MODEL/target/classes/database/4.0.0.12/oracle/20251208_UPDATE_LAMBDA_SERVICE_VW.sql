CREATE OR REPLACE VIEW ucmdb_lambdaservice_vw AS
    SELECT
        ls.*,
        src_node.name        AS start_node_name,
        end_node.name        AS end_node_name,
        src_node.site_name   AS start_site_name,
        end_node.site_name   AS end_site_name
        
    FROM
        lambdaservice       ls
        LEFT JOIN wdm_vw             src_node ON src_node.wdmid = ls.startnodeid
        LEFT JOIN wdm_vw             end_node ON end_node.wdmid = ls.endnodeid ;
        