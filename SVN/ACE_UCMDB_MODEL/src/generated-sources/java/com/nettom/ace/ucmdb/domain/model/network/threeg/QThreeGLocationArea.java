package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeGLocationArea is a Querydsl query type for ThreeGLocationArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeGLocationArea extends EntityPathBase<ThreeGLocationArea> {

    private static final long serialVersionUID = 2122773801L;

    public static final QThreeGLocationArea threeGLocationArea = new QThreeGLocationArea("threeGLocationArea");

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

    public QThreeGLocationArea(String variable) {
        super(ThreeGLocationArea.class, forVariable(variable));
    }

    public QThreeGLocationArea(Path<? extends ThreeGLocationArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeGLocationArea(PathMetadata metadata) {
        super(ThreeGLocationArea.class, metadata);
    }

}

