package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHss is a Querydsl query type for InvHss
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHss extends EntityPathBase<InvHss> {

    private static final long serialVersionUID = 783899513L;

    public static final QInvHss invHss = new QInvHss("invHss");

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

    public QInvHss(String variable) {
        super(InvHss.class, forVariable(variable));
    }

    public QInvHss(Path<? extends InvHss> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHss(PathMetadata metadata) {
        super(InvHss.class, metadata);
    }

}

