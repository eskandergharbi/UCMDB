CREATE OR REPLACE VIEW UCMDB_ASSET_TRACKING_VW as 
  SELECT
        to_char(cl.changeid) AS changeid,
        cl.versionid         AS versionid,
        cl.elementtype,
        cl.element_name,
        cl.businessid,
        acl.serial_number,
        acl.rfid,
        acl.tag,
        acl.site_name,
        acl.site_object_id,
        cl.changetime,
        cl.username,
        cle1.newvalue        AS action_type,
        cle2.newvalue        AS modell,
        cle3.newvalue        AS node,
        cle4.newvalue        AS node_type,
        cle5.newvalue        AS parentt,
        cle5.oldvalue        AS old_site,
        cle6.newvalue        AS port_holder,
        cle7.newvalue        AS slot_holder,
        NULL                 AS element_model,
        NULL                 AS warehouse_source_id,
        NULL                 AS warehouse_source_name,
        NULL                 AS warehouse_destination_id,
        NULL                 AS warehouse_destination_name
    FROM
        nep_asset_change_log acl
        LEFT JOIN nep_change_log       cl ON cl.changeid = acl.changeid
        LEFT JOIN nep_change_log_entry cle1 ON ( cle1.changeid = acl.changeid
                                                 AND cle1.attribute = 'actionType' )
        LEFT JOIN nep_change_log_entry cle2 ON ( cle2.changeid = acl.changeid
                                                 AND cle2.attribute = 'elementModel' )
        LEFT JOIN nep_change_log_entry cle3 ON ( cle3.changeid = acl.changeid
                                                 AND cle3.attribute = 'parentNodeName' )
        LEFT JOIN nep_change_log_entry cle4 ON ( cle4.changeid = acl.changeid
                                                 AND cle4.attribute = 'parentNodeType' )
        LEFT JOIN nep_change_log_entry cle5 ON ( cle5.changeid = acl.changeid
                                                 AND cle5.attribute = 'parentName' )
        LEFT JOIN nep_change_log_entry cle6 ON ( cle6.changeid = acl.changeid
                                                 AND cle6.attribute = 'portHolder' )
        LEFT JOIN nep_change_log_entry cle7 ON ( cle7.changeid = acl.changeid
                                                 AND cle7.attribute = 'slotHolder' )
    UNION
    SELECT
        wat.id                             AS changeid,
        ''                                 AS versionid,
        wat.asset_type                     AS elementtype,
        NULL                               AS element_name,
        NULL                               AS business_id,
        wat.serial_number,
        wat.rfid,
        wat.tag,
        NULL                               AS site_name,
        NULL                               AS site_object_id,
        wat.tracker_date                   AS changetime,
        wat.insertedby                     AS username,
        NULL                               AS action_type,
        NULL                               AS model,
        NULL                               AS node,
        NULL                               AS node_type,
        NULL                               AS parent,
        NULL                               part_holder,
        NULL                               slot_holder,
        wat.warehouse_asset_tracker_status AS element_status,
        wat.model_number                   AS element_model,
        wat.warehouse_source_id            AS warehouse_source_id,
        wat.warehouse_source_name          AS warehouse_source_name,
        wat.warehouse_destination_id       AS warehouse_destination_id,
        wat.warehouse_destination_name     AS warehouse_destination_name
    FROM
        warehouse_asset_tracker wat;