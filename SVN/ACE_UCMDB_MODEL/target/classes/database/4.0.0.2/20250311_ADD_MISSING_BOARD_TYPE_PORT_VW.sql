CREATE OR REPLACE VIEW ucmdb_board_type_port_vw AS
    SELECT
    	bt.boardtypeid || '_' ||    btp.id   as id,
        bt.boardtypeid        AS board_type_id,
        btp.id                AS board_type_port_id,
        btp.port_type         AS port_type,
        btp.port_index        AS port_index,
        btp.port_frequency    AS port_frequency,
        btp.port_caption      AS port_caption,
        btp.drawing_index     AS drawing_index,
        btp.xpercentage       AS x_percentage,
        btp.ypercentage       AS y_percentage,
        btp.widthpercentage   AS width_percentage,
        btp.heightpercentage  AS height_percentage,
        btp.portflowdirection AS portflowdirection,
        btp.hasfunctionnality,
        btp.TECHNOLOGY,
        btp.PortMeduimType
    FROM
             boardtype bt
        INNER JOIN boardtype_ports btp ON btp.board_type_id = bt.boardtypeid;
