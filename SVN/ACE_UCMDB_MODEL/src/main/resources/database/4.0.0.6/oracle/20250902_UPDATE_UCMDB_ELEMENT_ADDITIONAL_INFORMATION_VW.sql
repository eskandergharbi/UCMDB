CREATE OR REPLACE VIEW UCMDB_ELEMENT_ADDITIONAL_INFORMATION_VW AS
   WITH COMBINEDRESULTS AS (
     -- First query (LEFT JOIN)
    SELECT
        EAI.ADDITIONALINFOID AS ID,
        EAI.VALUE,
        EAI.VERSIONID,
        EAI.SUBNETSTATUS,
        EAI.NET_STATUS,
        EAI.INSERTEDBY,
        EAI.INSERTDATE,
        EAI.FIXEDREF,
        EAI.EXTERNAL_CODE,
        EAI.ELEMENTTYPE,
        EAI.ELEMENTID,
        EAI.DTYPE,
        EAI.DOCUMENTID,
        EAI.CHANGEDBY,
        EAI.CHANGEDATE,
        EAI.CATEGORY,
        EAI.ATTRIBUTE,
        EAI.ADDITIONALINFOID,
        TO_CHAR(EAI.NOTE)    AS NOTE
    FROM
        ELEMENTADDITIONALINFO EAI
    UNION ALL

    -- Second query (RIGHT JOIN with NULL check)
    SELECT
        NE.NODE_ID
        || '_'
        || ECA.NAME                  AS ID,
        ECA.DEFAULT_VALUE            AS VALUE,
        NE.VERSIONID                 AS VERSIONID,
        NULL                         AS SUBNETSTATUS,
        NULL                         AS NET_STATUS,
        NULL                         AS INSERTEDBY,
        NULL                         AS INSERTDATE,
        ECA.ATTRIBUTEID              AS FIXEDREF,
        NULL                         AS EXTERNAL_CODE,
        AIAT.ELEMENTTYPE             AS ELEMENTTYPE,
        NE.NODE_ID                   AS ELEMENTID,
        'ElementAdditionalInfoFixed' AS DTYPE,
        NULL                         AS DOCUMENTID,
        NULL                         AS CHANGEDBY,
        NULL                         AS CHANGEDATE,
        ECA.DEFAULT_CATEGORY         AS CATEGORY,
        ECA.NAME                     AS ATTRIBUTE,
        NULL                         AS ADDITIONALINFOID,
        ''                           AS NOTE
    FROM
             ELEMENTCUSTOMIZEDATTRIBUTE ECA
        INNER JOIN ADDITIONALINFOATTRIBUTETYPE AIAT ON ECA.ATTRIBUTEID = AIAT.ATTRIBUTEID
        LEFT JOIN NE_VIEW                     NE ON NE.NODE_TYPE = AIAT.ELEMENTTYPE
        
        -- site fixed
          UNION ALL
         SELECT
        SITE.SITEID
        || '_'
        || ECA.NAME                  AS ID,
        ECA.DEFAULT_VALUE            AS VALUE,
        SITE.VERSIONID                 AS VERSIONID,
        NULL                         AS SUBNETSTATUS,
        NULL                         AS NET_STATUS,
        NULL                         AS INSERTEDBY,
        NULL                         AS INSERTDATE,
        ECA.ATTRIBUTEID              AS FIXEDREF,
        NULL                         AS EXTERNAL_CODE,
        'Site'             AS ELEMENTTYPE,
        SITE.SITEID                   AS ELEMENTID,
        'ElementAdditionalInfoFixed' AS DTYPE,
        NULL                         AS DOCUMENTID,
        NULL                         AS CHANGEDBY,
        NULL                         AS CHANGEDATE,
        ECA.DEFAULT_CATEGORY         AS CATEGORY,
        ECA.NAME                     AS ATTRIBUTE,
        NULL                         AS ADDITIONALINFOID,
        ''                           AS NOTE
    FROM
             ELEMENTCUSTOMIZEDATTRIBUTE ECA
        INNER JOIN ADDITIONALINFOATTRIBUTETYPE AIAT ON ECA.ATTRIBUTEID = AIAT.ATTRIBUTEID
        LEFT JOIN SITE                     SITE ON  AIAT.ELEMENTTYPE='Site'
        
        )
        
        -- Deduplication by elementtype and attribute
SELECT
    *
FROM (
    SELECT COMBINEDRESULTS.*,
           ROW_NUMBER() OVER (PARTITION BY ELEMENTID, ATTRIBUTE , CASE WHEN ID IS NULL THEN 1 ELSE 2 END ORDER BY ADDITIONALINFOID ASC) AS ROW_NUM
    FROM COMBINEDRESULTS
) RANKED
WHERE ROW_NUM = 1;

