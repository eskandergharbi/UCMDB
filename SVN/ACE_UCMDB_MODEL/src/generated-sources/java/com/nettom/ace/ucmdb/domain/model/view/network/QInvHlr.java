package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHlr is a Querydsl query type for InvHlr
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHlr extends EntityPathBase<InvHlr> {

    private static final long serialVersionUID = 783899295L;

    public static final QInvHlr invHlr = new QInvHlr("invHlr");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Integer> maxNbSubscribers = createNumber("maxNbSubscribers", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvHlr(String variable) {
        super(InvHlr.class, forVariable(variable));
    }

    public QInvHlr(Path<? extends InvHlr> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHlr(PathMetadata metadata) {
        super(InvHlr.class, metadata);
    }

}

