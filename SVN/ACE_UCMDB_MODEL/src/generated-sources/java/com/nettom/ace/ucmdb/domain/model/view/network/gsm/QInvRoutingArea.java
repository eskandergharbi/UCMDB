package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRoutingArea is a Querydsl query type for InvRoutingArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRoutingArea extends EntityPathBase<InvRoutingArea> {

    private static final long serialVersionUID = 2042473393L;

    public static final QInvRoutingArea invRoutingArea = new QInvRoutingArea("invRoutingArea");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Float> allowedPagingBlockingRate = createNumber("allowedPagingBlockingRate", Float.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath DType = createString("DType");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Long> maxNbPagingMessages = createNumber("maxNbPagingMessages", Long.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> pagingLoadFactor = createNumber("pagingLoadFactor", Float.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInvRoutingArea(String variable) {
        super(InvRoutingArea.class, forVariable(variable));
    }

    public QInvRoutingArea(Path<? extends InvRoutingArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRoutingArea(PathMetadata metadata) {
        super(InvRoutingArea.class, metadata);
    }

}

