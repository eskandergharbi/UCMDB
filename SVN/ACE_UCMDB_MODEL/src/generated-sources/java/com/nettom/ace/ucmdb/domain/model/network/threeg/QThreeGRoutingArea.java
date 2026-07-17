package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeGRoutingArea is a Querydsl query type for ThreeGRoutingArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeGRoutingArea extends EntityPathBase<ThreeGRoutingArea> {

    private static final long serialVersionUID = -1612391860L;

    public static final QThreeGRoutingArea threeGRoutingArea = new QThreeGRoutingArea("threeGRoutingArea");

    public final NumberPath<Float> allowedPagingBlockingRate = createNumber("allowedPagingBlockingRate", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Long> maxNbPagingMessages = createNumber("maxNbPagingMessages", Long.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> pagingLoadFactor = createNumber("pagingLoadFactor", Float.class);

    public final StringPath versionId = createString("versionId");

    public QThreeGRoutingArea(String variable) {
        super(ThreeGRoutingArea.class, forVariable(variable));
    }

    public QThreeGRoutingArea(Path<? extends ThreeGRoutingArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeGRoutingArea(PathMetadata metadata) {
        super(ThreeGRoutingArea.class, metadata);
    }

}

