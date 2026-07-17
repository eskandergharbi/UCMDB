CREATE OR REPLACE VIEW ucmdb_subscriber_vw AS
    SELECT
    sub.*,
    stc.service_type     AS service_type_name,
    stc.class_of_service AS service_category,
    neps.name            AS status_name,
    fsp.profile_type     AS profile_type
FROM
    subscriber                 sub
    LEFT JOIN service_type_configuration stc ON sub.service_type_id = stc.id
    LEFT JOIN nepstatus                  neps ON sub.net_status = neps.id
    LEFT JOIN fixed_service_profile      fsp ON sub.service_profile_id = fsp.id
        