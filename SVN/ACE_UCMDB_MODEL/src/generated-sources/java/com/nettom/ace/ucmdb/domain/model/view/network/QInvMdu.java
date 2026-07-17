package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMdu is a Querydsl query type for InvMdu
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMdu extends EntityPathBase<InvMdu> {

    private static final long serialVersionUID = 783903855L;

    public static final QInvMdu invMdu = new QInvMdu("invMdu");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath siteExcCode = createString("siteExcCode");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvMdu(String variable) {
        super(InvMdu.class, forVariable(variable));
    }

    public QInvMdu(Path<? extends InvMdu> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMdu(PathMetadata metadata) {
        super(InvMdu.class, metadata);
    }

}

