package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMasks is a Querydsl query type for InvMasks
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMasks extends EntityPathBase<InvMasks> {

    private static final long serialVersionUID = 1712239992L;

    public static final QInvMasks invMasks = new QInvMasks("invMasks");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath maskType = createString("maskType");

    public final StringPath maskTypeId = createString("maskTypeId");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath versionId = createString("versionId");

    public QInvMasks(String variable) {
        super(InvMasks.class, forVariable(variable));
    }

    public QInvMasks(Path<? extends InvMasks> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMasks(PathMetadata metadata) {
        super(InvMasks.class, metadata);
    }

}

