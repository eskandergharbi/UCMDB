package com.nettom.ace.ucmdb.domain.model.network.zone;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNpsZone is a Querydsl query type for NpsZone
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNpsZone extends EntityPathBase<NpsZone> {

    private static final long serialVersionUID = 1379356322L;

    public static final QNpsZone npsZone = new QNpsZone("npsZone");

    public final StringPath area = createString("area");

    public final NumberPath<Double> areaM = createNumber("areaM", Double.class);

    public final StringPath backGroudColor = createString("backGroudColor");

    public final StringPath borderColor = createString("borderColor");

    public final EnumPath<AreaBoundaryTypes> boundaryType = createEnum("boundaryType", AreaBoundaryTypes.class);

    public final StringPath category = createString("category");

    public final BooleanPath defaultZone = createBoolean("defaultZone");

    public final StringPath displayName = createString("displayName");

    // custom
    public final com.querydsl.spatial.locationtech.jts.JTSPolygonPath geometry = new com.querydsl.spatial.locationtech.jts.JTSPolygonPath(forProperty("geometry"));

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath networkId = createString("networkId");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentZone = createString("parentZone");

    public final EnumPath<ZoneCategory> zoneCategory = createEnum("zoneCategory", ZoneCategory.class);

    public final StringPath zoneType = createString("zoneType");

    public QNpsZone(String variable) {
        super(NpsZone.class, forVariable(variable));
    }

    public QNpsZone(Path<? extends NpsZone> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNpsZone(PathMetadata metadata) {
        super(NpsZone.class, metadata);
    }

}

