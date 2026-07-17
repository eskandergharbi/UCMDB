CREATE OR REPLACE VIEW ucmdb_odf_vw AS
    SELECT
        odf.*,
        odft.name     AS odf_type_name,
        odft.category AS category_type,
        s.objectid    AS site_objectid,
        s.name        AS site_name,
        s.latitude AS site_latitude,
        s.longitude AS site_longitude,
        nep.name      AS net_status_name,
        os.name       AS optical_splitter_name,
        CASE
            WHEN odf.parenttype = 'ODF'
                 OR odf.parenttype = 'AP' THEN
                odf_parent.name
            WHEN odf.parenttype = 'OPTICALSPLITTER' THEN
                os.name
            WHEN odf.parenttype = 'EXCHANGE'        THEN
                parent_site.name
            ELSE
                ''
        END           AS parentname,
        CASE
            WHEN odf.parenttype = 'ODF'
                 OR odf.parenttype = 'AP' THEN
                odf_parent.objectid
            WHEN odf.parenttype = 'OPTICALSPLITTER' THEN
                os.objectid
            WHEN odf.parenttype = 'EXCHANGE'        THEN
                parent_site.objectid
            ELSE
                ''
        END           AS parent_objectid
    FROM
        odf
        LEFT JOIN odf              odf_parent ON odf_parent.odfid = odf.parentid
        LEFT JOIN site             parent_site ON parent_site.siteid = odf.parentid
        LEFT JOIN odftype          odft ON odft.odftypeid = odf.odftypeid
        LEFT JOIN site             s ON s.siteid = odf.siteid
        LEFT JOIN nepstatus        nep ON nep.id = odf.net_status
        LEFT JOIN optical_splitter os ON os.id = odf.parentid
                                         AND ( odf.parenttype = 'ODF'
                                               OR odf.parenttype = 'AP' );