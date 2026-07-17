package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMultiTechnologyAccess is a Querydsl query type for InvMultiTechnologyAccess
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMultiTechnologyAccess extends EntityPathBase<InvMultiTechnologyAccess> {

    private static final long serialVersionUID = -609578662L;

    public static final QInvMultiTechnologyAccess invMultiTechnologyAccess = new QInvMultiTechnologyAccess("invMultiTechnologyAccess");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvMultiTechnologyAccess(String variable) {
        super(InvMultiTechnologyAccess.class, forVariable(variable));
    }

    public QInvMultiTechnologyAccess(Path<? extends InvMultiTechnologyAccess> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMultiTechnologyAccess(PathMetadata metadata) {
        super(InvMultiTechnologyAccess.class, metadata);
    }

}

