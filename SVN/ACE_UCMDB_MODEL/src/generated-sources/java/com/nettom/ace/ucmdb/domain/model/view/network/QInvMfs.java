package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMfs is a Querydsl query type for InvMfs
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMfs extends EntityPathBase<InvMfs> {

    private static final long serialVersionUID = 783903915L;

    public static final QInvMfs invMfs = new QInvMfs("invMfs");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvMfs(String variable) {
        super(InvMfs.class, forVariable(variable));
    }

    public QInvMfs(Path<? extends InvMfs> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMfs(PathMetadata metadata) {
        super(InvMfs.class, metadata);
    }

}

