CREATE OR REPLACE VIEW ucmdb_element_additional_information_vw AS
   WITH CombinedResults AS (
    -- First query (LEFT JOIN)
    SELECT
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.elementtype || '_' || ecav.name ELSE eai.additionalinfoid END AS additionalinfoid,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.elementtype ELSE eai.elementtype END AS elementtype,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.name ELSE eai.attribute END AS attribute,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.default_value ELSE eai.value END AS value,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.default_category ELSE eai.category END AS category,
        eai.elementid,
        eai.versionid,
        eai.additionalinfoid AS id
    FROM
        elementadditionalinfo eai
        LEFT JOIN (
            SELECT
                eca.name,
                aiat.elementtype,
                eca.default_value,
                eca.default_category
            FROM
                elementcustomizedattribute eca
                INNER JOIN additionalinfoattributetype aiat ON eca.attributeid = aiat.attributeid
        ) ecav ON ecav.name = eai.attribute AND ecav.elementtype = eai.elementtype

    UNION ALL

    -- Second query (RIGHT JOIN with NULL check)
    SELECT
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.elementtype || '_' || ecav.name ELSE eai.additionalinfoid END AS additionalinfoid,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.elementtype ELSE eai.elementtype END AS elementtype,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.name ELSE eai.attribute END AS attribute,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.default_value ELSE eai.value END AS value,
        CASE WHEN eai.additionalinfoid IS NULL THEN ecav.default_category ELSE eai.category END AS category,
        eai.elementid,
        eai.versionid,
        eai.additionalinfoid AS id
    FROM
        elementadditionalinfo eai
        RIGHT JOIN (
            SELECT
                eca.name,
                aiat.elementtype,
                eca.default_value,
                eca.default_category
            FROM
                elementcustomizedattribute eca
                INNER JOIN additionalinfoattributetype aiat ON eca.attributeid = aiat.attributeid
        ) ecav ON ecav.name = eai.attribute AND ecav.elementtype = eai.elementtype AND eai.additionalinfoid IS NULL
)

-- Deduplication by elementtype and attribute
SELECT
    additionalinfoid,
    elementtype,
    attribute,
    value,
    category,
    elementid,
    versionid,
    id
FROM (
    SELECT CombinedResults.*,
           ROW_NUMBER() OVER (PARTITION BY elementtype, attribute ORDER BY additionalinfoid DESC) AS row_num
    FROM CombinedResults
) ranked
WHERE row_num = 1;
