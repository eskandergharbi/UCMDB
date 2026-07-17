CREATE OR REPLACE VIEW UCMDB_ODF_VW AS
    SELECT
        ODF.*,
        ODFT.NAME     AS ODF_TYPE_NAME,
        ODFT.CATEGORY AS CATEGORY_TYPE,
        S.OBJECTID    AS SITE_OBJECTID,
        S.NAME        AS SITE_NAME,
        S.LATITUDE AS SITE_LATITUDE,
        S.LONGITUDE AS SITE_LONGITUDE,
        NEP.NAME      AS NET_STATUS_NAME,
        OS.NAME       AS OPTICAL_SPLITTER_NAME,
        CASE
            WHEN ODF.PARENTTYPE = 'ODF'
                 OR ODF.PARENTTYPE = 'AP' THEN
                ODF_PARENT.NAME
            WHEN ODF.PARENTTYPE = 'OPTICALSPLITTER' THEN
                OS.NAME
            WHEN ODF.PARENTTYPE = 'EXCHANGE'        THEN
                PARENT_SITE.NAME
            ELSE
                ''
        END           AS PARENTNAME,
        CASE
            WHEN ODF.PARENTTYPE = 'ODF'
                 OR ODF.PARENTTYPE = 'AP' THEN
                ODF_PARENT.OBJECTID
            WHEN ODF.PARENTTYPE = 'OPTICALSPLITTER' THEN
                OS.OBJECTID
            WHEN ODF.PARENTTYPE = 'EXCHANGE'        THEN
                PARENT_SITE.OBJECTID
            ELSE
                ''
        END           AS PARENT_OBJECTID
    FROM
        ODF
        LEFT JOIN ODF              ODF_PARENT ON ODF_PARENT.ODFID = ODF.PARENTID
        LEFT JOIN SITE             PARENT_SITE ON PARENT_SITE.SITEID = ODF.PARENTID
        LEFT JOIN ODFTYPE          ODFT ON ODFT.ODFTYPEID = ODF.ODFTYPEID
        LEFT JOIN SITE             S ON S.SITEID = ODF.SITEID
        LEFT JOIN NEPSTATUS        NEP ON NEP.ID = ODF.NET_STATUS
        LEFT JOIN OPTICAL_SPLITTER OS ON OS.ID = ODF.PARENTID
                                         AND ( ODF.PARENTTYPE = 'ODF'
                                               OR ODF.PARENTTYPE = 'AP' );