package com.nettom.ace.ucmdb.domain.model.network.zone;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QZonePoint is a Querydsl query type for ZonePoint
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QZonePoint extends EntityPathBase<ZonePoint> {

    private static final long serialVersionUID = 897848425L;

    public static final QZonePoint zonePoint = new QZonePoint("zonePoint");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> pointOrder = createNumber("pointOrder", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Double> vertexX = createNumber("vertexX", Double.class);

    public final NumberPath<Double> vertexY = createNumber("vertexY", Double.class);

    public final StringPath zone = createString("zone");

    public QZonePoint(String variable) {
        super(ZonePoint.class, forVariable(variable));
    }

    public QZonePoint(Path<? extends ZonePoint> path) {
        super(path.getType(), path.getMetadata());
    }

    public QZonePoint(PathMetadata metadata) {
        super(ZonePoint.class, metadata);
    }

}

