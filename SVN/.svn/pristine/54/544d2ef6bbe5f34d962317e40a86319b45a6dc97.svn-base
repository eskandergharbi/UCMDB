CREATE OR REPLACE VIEW additional_information_vw AS
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        nv.name           AS element_name,
        nv.objectid       AS element_object_id,
        nv.node_type      AS element_type,
        nv.typecategory   AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
        LEFT JOIN ne_view               nv ON eai.elementid = nv.node_id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        vertex.name       AS element_name,
        vertex.name       AS element_object_id,
        vt.name           AS element_type,
        vt.vertexcategory AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN vertex ON vertex.vertexid = eai.elementid
        LEFT JOIN vertextype            vt ON vertex.vertextype = vt.vertextypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        site.name         AS element_name,
        site.objectid     AS element_object_id,
        'Site'  AS element_type,
        site.name         AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
        LEFT JOIN site ON site.siteid = eai.elementid
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)     AS note,
        nep.name              AS status_name,
        repeater.repeatername AS element_name,
        repeater.objectid     AS element_object_id,
        rt.name               AS element_type,
        rt.name               AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN repeater ON repeater.repeaterid = eai.elementid
        LEFT JOIN repeatertype          rt ON repeater.repeatertypeid = rt.repeatertypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)   AS note,
        nep.name            AS status_name,
        ra.radioantennaname AS element_name,
        ra.objectid         AS element_object_id,
        rat.name            AS element_type,
        rat.name            AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
        LEFT JOIN radioantenna          ra ON ra.radioantennaid = eai.elementid
        LEFT JOIN radioantennatype      rat ON ra.radioantennatypeid = rat.radioantennatypeid
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        aa.name           AS element_name,
        aa.objectid       AS element_object_id,
        aat.name          AS element_type,
        aat.name          AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN antennaarm            aa ON aa.antennaarmid = eai.elementid
        LEFT JOIN antennaarmtype        aat ON aa.antennaarmtypeid = aat.antennaarmtypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)       AS note,
        nep.name                AS status_name,
        asup.antennasupportname AS element_name,
        asup.objectid           AS element_object_id,
        asupt.name              AS element_type,
        asupt.name              AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN antennasupport        asup ON asup.antennasupportid = eai.elementid
        LEFT JOIN antennasupporttype    asupt ON asup.antennasupporttypeid = asupt.antennasupporttypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)     AS note,
        nep.name              AS status_name,
        combiner.combinername AS element_name,
        combiner.objectid     AS element_object_id,
        ct.name               AS element_type,
        ct.name               AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN combiner ON combiner.combinerid = eai.elementid
        LEFT JOIN combinertype          ct ON combiner.combinertypeid = ct.combinertypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)     AS note,
        nep.name              AS status_name,
        splitter.splittername AS element_name,
        splitter.objectid     AS element_object_id,
        st.name               AS element_type,
        st.name               AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN splitter ON splitter.splitterid = eai.elementid
        LEFT JOIN splittertype          st ON splitter.splittertypeid = st.splittertypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        feeder.feedername AS element_name,
        feeder.objectid   AS element_object_id,
        aft.name          AS element_type,
        aft.name          AS element_catgeory
    FROM
        elementadditionalinfo  eai
        LEFT JOIN feeder ON feeder.feederid = eai.elementid
        LEFT JOIN accessories_feedertype aft ON feeder.feedertypeid = aft.feedertypeid
        LEFT JOIN nepstatus              nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        jumper.jumpername AS element_name,
        jumper.objectid   AS element_object_id,
        jt.name           AS element_type,
        jt.name           AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN jumper ON jumper.jumperid = eai.elementid
        LEFT JOIN jumpertype            jt ON jumper.jumpertypeid = jt.jumpertypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        tma.tmaname       AS element_name,
        tma.objectid      AS element_object_id,
        tt.name           AS element_type,
        tt.name           AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN tma ON tma.tmaid = eai.elementid
        LEFT JOIN tmatype               tt ON tma.tmatypeid = tt.tmatypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        tmb.tmbname       AS element_name,
        tmb.objectid      AS element_object_id,
        tt.name           AS element_type,
        tt.name           AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN tmb ON tmb.tmbid = eai.elementid
        LEFT JOIN tmbtype               tt ON tmb.tmbtypeid = tt.tmbtypeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)     AS note,
        sc.net_status         AS status_name,
        sc.nodename           AS element_name,
        sc.nodeid             AS element_object_id,
        sc.type               AS element_type,
        sc.node_type_category AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN sitecomponent         sc ON sc.sitecomponentid = eai.elementid
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)   AS note,
        nep.name            AS status_name,
        ne_vw.name
        || '/'
        || cab.cabinetindex AS element_name,
        ne_vw.objectid      AS element_object_id,
        'Cabinet'           AS element_type,
        NULL                AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nodecabinet           cab ON cab.cabinetid = eai.elementid
        INNER JOIN ne_view               ne_vw ON ne_vw.node_id = cab.nodeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note) AS note,
        nep.name          AS status_name,
        ne_vw.name
        || '/'
        || cab.cabinetindex
        || '/'
        || sh.shelfindex  AS element_name,
        ne_vw.objectid    AS element_object_id,
        'Shelf'           AS element_type,
        NULL              AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nodeshelf             sh ON sh.shelfid = eai.elementid
        INNER JOIN nodecabinet           cab ON cab.cabinetid = sh.cabinetid
        INNER JOIN ne_view               ne_vw ON ne_vw.node_id = cab.nodeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)         AS note,
        nep.name                  AS status_name,
        ne_vw.name
        || '/'
        || cab.cabinetindex
        || '/'
        || sh.shelfindex
        || '/'
        || slot.slotindex
        || '/'
        || board.boardindexonslot AS element_name,
        ne_vw.objectid            AS element_object_id,
        'Board'                   AS element_type,
        NULL                      AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nodeboard             board ON board.nodeboardid = eai.elementid
        INNER JOIN nodeslot              slot ON board.slotid = slot.slotid
        INNER JOIN nodeshelf             sh ON sh.shelfid = slot.shelfid
        INNER JOIN nodecabinet           cab ON cab.cabinetid = sh.cabinetid
        INNER JOIN ne_view               ne_vw ON ne_vw.node_id = cab.nodeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id
    UNION
    SELECT
        eai.value,
        eai.versionid,
        eai.subnetstatus,
        eai.net_status,
        eai.insertedby,
        eai.insertdate,
        eai.fixedref,
        eai.external_code,
        eai.elementtype,
        eai.elementid,
        eai.dtype,
        eai.documentid,
        eai.changedby,
        eai.changedate,
        eai.category,
        eai.attribute,
        eai.additionalinfoid,
        to_char(eai.note)    AS note,
        nep.name             AS status_name,
        ne_vw.name
        || '/'
        || cab.cabinetindex
        || '/'
        || sh.shelfindex
        || '/'
        || slot.slotindex
        || '/'
        || board.boardindexonslot
        || '/'
        || ni.interfaceindex AS element_name,
        ne_vw.objectid       AS element_object_id,
        'NodeInterface'      AS element_type,
        NULL                 AS element_catgeory
    FROM
        elementadditionalinfo eai
        LEFT JOIN nodeinterface         ni ON ni.nodeinterfaceid = eai.elementid
        LEFT JOIN nodeboard             board ON board.nodeboardid = ni.nodeboardid
        INNER JOIN nodeslot              slot ON board.slotid = slot.slotid
        INNER JOIN nodeshelf             sh ON sh.shelfid = slot.shelfid
        INNER JOIN nodecabinet           cab ON cab.cabinetid = sh.cabinetid
        INNER JOIN ne_view               ne_vw ON ne_vw.node_id = cab.nodeid
        LEFT JOIN nepstatus             nep ON eai.net_status = nep.id;