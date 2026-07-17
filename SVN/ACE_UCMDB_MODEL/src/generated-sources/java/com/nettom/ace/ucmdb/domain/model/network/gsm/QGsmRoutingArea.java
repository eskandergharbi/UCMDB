package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGsmRoutingArea is a Querydsl query type for GsmRoutingArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGsmRoutingArea extends EntityPathBase<GsmRoutingArea> {

    private static final long serialVersionUID = 1876794086L;

    public static final QGsmRoutingArea gsmRoutingArea = new QGsmRoutingArea("gsmRoutingArea");

    public final NumberPath<Float> allowedPagingBlockingRate = createNumber("allowedPagingBlockingRate", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Long> maxNbPagingMessages = createNumber("maxNbPagingMessages", Long.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> pagingLoadFactor = createNumber("pagingLoadFactor", Float.class);

    public final StringPath versionId = createString("versionId");

    public QGsmRoutingArea(String variable) {
        super(GsmRoutingArea.class, forVariable(variable));
    }

    public QGsmRoutingArea(Path<? extends GsmRoutingArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGsmRoutingArea(PathMetadata metadata) {
        super(GsmRoutingArea.class, metadata);
    }

}

