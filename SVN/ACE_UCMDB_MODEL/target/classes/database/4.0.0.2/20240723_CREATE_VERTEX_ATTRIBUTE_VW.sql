 CREATE OR REPLACE FUNCTION FROM_BASE64(T IN VARCHAR2) RETURN VARCHAR2 IS
BEGIN
	IF T IS NULL THEN 
	RETURN NULL ;
	ELSE 
  RETURN UTL_RAW.CAST_TO_VARCHAR2(UTL_ENCODE.BASE64_DECODE(UTL_RAW.CAST_TO_RAW(T)));
  end if;
END FROM_BASE64;


CREATE OR REPLACE VIEW ucmdb_vertex_attribute_vw AS
    SELECT
        vertex.vertexid || attribute.attributeid AS id,
        attribute.attributeid                    AS attribute,
        vertex.vertexid                          AS vertex,
        vav.value                              AS value,
        attribute.name                           AS attribute_name,
        attribute.attribute_type                 AS attribute_type
    FROM
             vertex vertex
        INNER JOIN vertextype           type ON vertex.vertextype = type.vertextypeid
        INNER JOIN attribute ON type.vertextypeid = attribute.vertextype
        LEFT JOIN vertexattributevalue vav ON vav.attribute = attribute.attributeid
                                              AND vertex.vertexid = vav.vertex
    ORDER BY
        id;