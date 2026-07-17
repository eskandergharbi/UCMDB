CREATE OR REPLACE VIEW ucmdb_node_board_vw AS
    SELECT
        nodeboard.nodeboardid                              AS id,
        nodeboard.boardindexonslot,
        boardtype.boardtypecode
        || ' '
        || cab.cabinetindex
        || '_'
        || nodeshelf.shelfindex
        || '_'
        || nodeslot.slotindex
        || '_'
        || nodeboard.boardindexonslot                      AS board_caption,
        ne_view.node_id                                    AS node_id,
        site.objectid                                      AS site_id,
        z.name                                             AS zone_name,
        cab.cabinetindex
        || '_'
        || nodeshelf.shelfindex
        || '_'
        || nodeslot.slotindex
        || '_'
        || nodeboard.boardindexonslot                      AS node_index,
        'Board'                                            AS asset_type,
        ne_view.objectid                                   AS node_object_id,
        ne_view.versionid,
        ne_view.name                                       AS node_name,
        ne_view.typecategory                               AS type_category,
        ne_view.node_type                                  AS node_type,
        nodeboard.boardserialnumber                        AS serial_number,
        nodeboard.partnumber                               AS part_number,
        boardtype.boardtypecode                            AS model_identifier,
        boardtype.boardtypeid							   AS model_identifier_id,
        nodeboard.description                              AS description,
        nodeboard.manufacturername                         AS vendor_name,
        nodeboard.xpicboardid                              AS xpicboardid,
        nodeboard.protectionboardid                        AS protectionboardid,
        to_char(nodeboard.manufacturingdate, 'YYYY-MM-DD') AS manufacture_date,
        cab.issuenumber,
        cab.cabinetindex                                   AS cabinetindex,
        nodeslot.slotindex                                 AS slotindex,
        nodeboard.caption                                  AS caption,
        nodeshelf.shelfindex                               AS shelfindex,
        site.parenthubsiteid                               AS hub_site_id,
        hsite.objectid                                     AS hub_site_object_id,
        nodeboard.ispmp									   AS ispmp,
        nodeboard.terminalid							   AS terminalid,
        nodeboard.farendid                                 AS farendid,
        nodeboard.model                                    AS model,
        nodeboard.insertdate                               AS insertdate,
        nodeboard.dumps_serial_number
    FROM
             nodeboard
        INNER JOIN nodeslot ON nodeslot.slotid = nodeboard.slotid
        LEFT JOIN nodeshelf ON nodeshelf.shelfid = nodeslot.shelfid
        LEFT JOIN nodecabinet   cab ON cab.cabinetid = nodeshelf.cabinetid
        INNER JOIN boardtype ON boardtype.boardtypecode = nodeboard.boardtypecode
        INNER JOIN ne_view ON ne_view.node_id = cab.nodeid
        INNER JOIN site ON site.siteid = ne_view.siteid
        LEFT JOIN site          hsite ON site.parenthubsiteid = hsite.siteid
        LEFT JOIN zone          z ON z.zone_id = site.zone_id
        LEFT JOIN shelftypeslot st ON nodeslot.shelftypeslotid = st.shelftypeslotid;