CREATE OR REPLACE VIEW ucmdb_qos_configuration_item_vw AS
    SELECT
        qos_item.*,
        command.display_name AS command_name,
        CASE
            WHEN command.id = 'CARCIR' THEN
                NULL /** TODO **/
            ELSE
                param.display_name
                || ' '
                || (
                    SELECT
                        LISTAGG(pi.parameter_value, ' ') WITHIN GROUP(
                        ORDER BY
                            pi.parameter_value
                        )
                    FROM
                        parameter_instance pi
                    WHERE
                        pi.command_instance_id = command_ins.id
                )
        END                  AS value,
        hc.name              AS huawei_classifier,
        hb.name              AS huawei_behavior,
        pm.name              AS policy_map_name,
        ccm.name             AS class_map_name
    FROM
        qos_configuration_item qos_item
        LEFT JOIN qos_configuration_item hc ON qos_item.classifier_id = hc.id
        LEFT JOIN qos_configuration_item hb ON qos_item.behavior_id = hc.id
        LEFT JOIN qos_configuration_item pm ON qos_item.policy_map_id = pm.id
        LEFT JOIN qos_configuration_item ccm ON qos_item.class_map_id = ccm.id
        LEFT JOIN command_instance       command_ins ON to_char(qos_item.id) = to_char(command_ins.qos_conf_item_id)
        LEFT JOIN command                command ON to_char(command.id) = to_char(command_ins.comman_id)
        LEFT JOIN parameter              param ON param.command_id = command.id;