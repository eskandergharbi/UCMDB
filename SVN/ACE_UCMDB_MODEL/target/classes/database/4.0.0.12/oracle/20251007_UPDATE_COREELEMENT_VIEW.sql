CREATE OR REPLACE VIEW COREELEMENT_VW AS 
SELECT
    co_element.*,
    s.name AS site_name,
    s.latitude,
    s.longitude,
    s.provisioneddate,
    s.objectid AS site_objectid,
    type.name AS type_name,
    type.category AS type_categorie,
    op.name AS operator_name,
    nep.name AS net_status_name,
    manufacturer.name  AS MANUFACTURER_NAME,
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'GGSN'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS GGSN,
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'HLR'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS HLR,
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'MGW'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS MGW,
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'MME'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS MME,
    
     CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'MSS'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS MSS,
    
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'PGW'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS PGW,
    
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'SGSN'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS SGSN,
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'SGW'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS SGW,
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'SoftSwitch'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS SoftSwitch,
    
    CASE
        WHEN (
            SELECT count(*)
            FROM coreElement_functRole ce_fr 
            LEFT JOIN FunctionalRole fr ON ce_fr.functionalroleid = fr.functionalroleid
            WHERE ce_fr.COREELEMENTID = co_element.COREELEMENTID AND fr.name = 'STP'
        ) > 0 THEN 'true'
        ELSE 'false'
    END AS STP
    
    
FROM
    CoreElement co_element
    LEFT JOIN site s ON s.siteid = co_element.siteid
    LEFT JOIN CoreElementType type ON co_element.coreelementtypeid = type.coreelementtypeid
    LEFT JOIN MANUFACTURER    ON TYPE.MANUFACTURERID = MANUFACTURER.MANUFACTURERID
    LEFT JOIN operator op ON op.operatorid = co_element.operatorid
    LEFT JOIN NepStatus nep ON nep.id = co_element.net_status;
