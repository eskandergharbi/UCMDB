CREATE OR REPLACE VIEW FO_CABLE_DETAILS_VW AS 
SELECT DISTINCT
    fc.*,
    fb.name AS fobuffertube_name,
    fs.name AS fostrand_name,
    oc.element1id,
    oc.element2id,
    CASE 
        WHEN oc.element1id IS NOT NULL AND oc.element2id IS NOT NULL THEN 'Connected'
        ELSE 'Not Connected'
    END AS status
FROM focable fc
LEFT JOIN fobuffertube fb ON fb.cableid = fc.id
LEFT JOIN fostrand fs ON fs.tubeid = fb.id
LEFT JOIN ospconnection oc ON oc.connectionid = fc.id;
