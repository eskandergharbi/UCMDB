CREATE OR REPLACE VIEW optical_splitter_vw AS
    SELECT
        os.*,
        s.objectid AS site_objectid,
        s.name     AS site_name,
        ost.name   AS osplitter_type_name,
        nep.name   AS net_status_name,
        manuf.name AS manufactuer_name,
        CASE
            WHEN os.parenttype = 'ODF'
                 OR os.parenttype = 'AP' THEN
                odf.name
            WHEN os.parenttype = 'EXCHANGE' THEN
                s.name
            ELSE
                ''
        END        AS parentname
    FROM
        optical_splitter      os
        LEFT JOIN site                  s ON s.siteid = os.siteid
        LEFT JOIN optical_splitter_type ost ON ost.id = os.osplitter_type_id
        LEFT JOIN nepstatus             nep ON nep.id = os.net_status
        LEFT JOIN manufacturer          manuf ON ost.manufacturerid = manuf.manufacturerid
        LEFT JOIN odf ON odf.parentid = os.parentid
                         AND ( os.parenttype = 'ODF'
                               OR os.parenttype = 'AP' );