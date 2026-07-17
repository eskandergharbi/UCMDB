package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGsmLocationArea is a Querydsl query type for GsmLocationArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGsmLocationArea extends EntityPathBase<GsmLocationArea> {

    private static final long serialVersionUID = -1381611569L;

    public static final QGsmLocationArea gsmLocationArea = new QGsmLocationArea("gsmLocationArea");

    public final NumberPath<Float> allowedPagingBlockingRate = createNumber("allowedPagingBlockingRate", Float.class);

    public final NumberPath<Double> bhNbSubscriber = createNumber("bhNbSubscriber", Double.class);

    public final NumberPath<Double> bhTraffic = createNumber("bhTraffic", Double.class);

    public final StringPath id = createString("id");

    public final BooleanPath inNRA = createBoolean("inNRA");

    public final NumberPath<Long> maxNbPagingMessages = createNumber("maxNbPagingMessages", Long.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> pagingLoadFactor = createNumber("pagingLoadFactor", Float.class);

    public final StringPath versionId = createString("versionId");

    public QGsmLocationArea(String variable) {
        super(GsmLocationArea.class, forVariable(variable));
    }

    public QGsmLocationArea(Path<? extends GsmLocationArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGsmLocationArea(PathMetadata metadata) {
        super(GsmLocationArea.class, metadata);
    }

}

