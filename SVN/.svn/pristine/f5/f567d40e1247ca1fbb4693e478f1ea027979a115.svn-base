CREATE OR REPLACE VIEW UCMDB_NODE_BOARD_VW AS
    SELECT
        NODEBOARD.NODEBOARDID                              AS ID,
        NODEBOARD.BOARDINDEXONSLOT,
        BOARDTYPE.BOARDTYPECODE
        || ' '
        || CAB.CABINETINDEX
        || '_'
        || NODESHELF.SHELFINDEX
        || '_'
        || NODESLOT.SLOTINDEX
        || '_'
        || NODEBOARD.BOARDINDEXONSLOT                      AS BOARD_CAPTION,
        NE_VIEW.NODE_ID                                    AS NODE_ID,
        SITE.OBJECTID                                      AS SITE_ID,
        Z.NAME                                             AS ZONE_NAME,
        CAB.CABINETINDEX
        || '_'
        || NODESHELF.SHELFINDEX
        || '_'
        || NODESLOT.SLOTINDEX
        || '_'
        || NODEBOARD.BOARDINDEXONSLOT                      AS NODE_INDEX,
        'Board'                                            AS ASSET_TYPE,
        NE_VIEW.OBJECTID                                   AS NODE_OBJECT_ID,
        NE_VIEW.VERSIONID,
        NE_VIEW.NAME                                       AS NODE_NAME,
        NE_VIEW.TYPECATEGORY                               AS TYPE_CATEGORY,
        NE_VIEW.NODE_TYPE                                  AS NODE_TYPE,
        NODEBOARD.BOARDSERIALNUMBER                        AS SERIAL_NUMBER,
        NODEBOARD.PARTNUMBER                               AS PART_NUMBER,
        BOARDTYPE.BOARDTYPECODE                            AS MODEL_IDENTIFIER,
        BOARDTYPE.BOARDTYPEID							   AS MODEL_IDENTIFIER_ID,
        NODEBOARD.DESCRIPTION                              AS DESCRIPTION,
        NODEBOARD.MANUFACTURERNAME                         AS VENDOR_NAME,
        NODEBOARD.XPICBOARDID                              AS XPICBOARDID,
        NODEBOARD.PROTECTIONBOARDID                        AS PROTECTIONBOARDID,
         TO_CHAR(NODEBOARD.MANUFACTURINGDATE, 'YYYY-MM-DD') AS MANUFACTURE_DATE,
        CAB.ISSUENUMBER,
        CAB.CABINETINDEX                                   AS CABINETINDEX,
        NODESLOT.SLOTINDEX                                 AS SLOTINDEX,
        NODEBOARD.CAPTION                                  AS CAPTION,
        NODESHELF.SHELFINDEX                               AS SHELFINDEX,
        SITE.PARENTHUBSITEID                               AS HUB_SITE_ID,
        HSITE.OBJECTID                                     AS HUB_SITE_OBJECT_ID,
        NODEBOARD.ISPMP									   AS ISPMP,
        NODEBOARD.TERMINALID							   AS TERMINALID,
        NODEBOARD.FARENDID                                 AS FARENDID,
        NODEBOARD.MODEL                                    AS MODEL,
           NODEBOARD.DUMPS_SERIAL_NUMBER
    FROM
             NODEBOARD
        INNER JOIN NODESLOT ON NODESLOT.SLOTID = NODEBOARD.SLOTID
        LEFT JOIN NODESHELF ON NODESHELF.SHELFID = NODESLOT.SHELFID
        LEFT JOIN NODECABINET   CAB ON CAB.CABINETID = NODESHELF.CABINETID
        INNER JOIN BOARDTYPE ON BOARDTYPE.BOARDTYPEID = NODEBOARD.BOARDTYPECODE
        INNER JOIN NE_VIEW ON NE_VIEW.NODE_ID = CAB.NODEID
        INNER JOIN SITE ON SITE.SITEID = NE_VIEW.SITEID
        LEFT JOIN SITE          HSITE ON SITE.PARENTHUBSITEID = HSITE.SITEID
        LEFT JOIN ZONE          Z ON Z.ZONE_ID = SITE.ZONE_ID
        LEFT JOIN SHELFTYPESLOT ST ON NODESLOT.SHELFTYPESLOTID = ST.SHELFTYPESLOTID;