CREATE OR REPLACE VIEW ucmdb_board_type_vw AS
    SELECT
        st.shelftypeid,
        bt.boardtypeid        AS board_type_id,
        bt.boardtypecode      AS board_type_code,
        bt.description        AS description,
        bt.nodetype           AS node_type,
        bt.displaydescription AS display_description,
        bt.startingindex      AS starting_index,
        bt.height             AS height,
        bt.width              AS width,
        bt.hasxpic            AS hasxpic,
        bt.ispmp as ispmp,
        bt.power as power
    FROM
        boardtype          bt
        LEFT JOIN shelftypeboardtype stbt ON stbt.boardtypeid = bt.boardtypeid
        LEFT JOIN shelftype          st ON st.shelftypeid = stbt.shelftypeid;