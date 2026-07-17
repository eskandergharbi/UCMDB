CREATE OR REPLACE VIEW ran_interface_port_vw AS
    SELECT
        ranport.*,
        CASE
            WHEN ranport.dtype = 'Virtual' THEN
                nodeinterface.interfacename
            ELSE
                ranport.port_key
        END AS port_name
    FROM
        ranlogicalinterfaceport ranport
        LEFT JOIN nodeinterface           nodeinterface ON ranport.port_key = nodeinterface.nodeinterfaceid;