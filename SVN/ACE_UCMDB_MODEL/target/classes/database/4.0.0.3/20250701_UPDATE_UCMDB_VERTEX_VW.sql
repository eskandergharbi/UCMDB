CREATE OR REPLACE VIEW ucmdb_vertex_vw AS
    SELECT
        vertex.*,
        parent.name         AS parent_name,
        site.objectid       AS site_objectid,
        site.name           AS site_name,
        type.name           AS type_name,
        type.description    AS type_description,
        type.vertexcategory AS vertexcategory,
        nep.pe_status_name  AS status_name,
        site.versionid      AS version_id,
        site.latitude       AS site_lat,
        site.longitude      AS site_long,
        manufacturer.name   AS manufacturer_name
    FROM
        vertex       vertex
        LEFT JOIN pe_status    nep ON nep.pe_status_id = vertex.PE_STATUS_ID
        INNER JOIN vertextype   type ON vertex.vertextype = type.vertextypeid
        LEFT JOIN site         site ON vertex.site = site.siteid
        LEFT JOIN vertex       parent ON vertex.vertexparent = parent.vertexid
        LEFT JOIN manufacturer manufacturer ON manufacturer.manufacturerid = vertex.manufacturer;

CREATE OR REPLACE VIEW ucmdb_vertex_type_vw AS
    SELECT
        type.*,
        catalog.name AS catalog_name,
        nep.pe_status_name,
        nep.pe_status_description
        
    FROM
        vertextype type
        LEFT JOIN vertextype catalog ON type.vertexptid = catalog.vertextypeid
        LEFT JOIN pe_status    nep ON nep.pe_status_id = type.PE_STATUS_ID;
   
CREATE OR REPLACE VIEW ucmdb_manufacturer_vw AS
    SELECT
        manuf.* 
    FROM
        manufacturer manuf ;