package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGisLayerInfoMap is a Querydsl query type for GisLayerInfoMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGisLayerInfoMap extends EntityPathBase<GisLayerInfoMap> {

    private static final long serialVersionUID = -1491975653L;

    public static final QGisLayerInfoMap gisLayerInfoMap = new QGisLayerInfoMap("gisLayerInfoMap");

    public final SimplePath<GisLayerInfoMapPK> id = createSimple("id", GisLayerInfoMapPK.class);

    public final DateTimePath<java.util.Date> importDate = createDateTime("importDate", java.util.Date.class);

    public final BooleanPath isVisible = createBoolean("isVisible");

    public final ArrayPath<byte[], Byte> layerData = createArray("layerData", byte[].class);

    public QGisLayerInfoMap(String variable) {
        super(GisLayerInfoMap.class, forVariable(variable));
    }

    public QGisLayerInfoMap(Path<? extends GisLayerInfoMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGisLayerInfoMap(PathMetadata metadata) {
        super(GisLayerInfoMap.class, metadata);
    }

}

