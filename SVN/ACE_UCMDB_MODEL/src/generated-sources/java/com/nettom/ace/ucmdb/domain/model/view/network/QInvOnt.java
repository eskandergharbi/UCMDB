package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOnt is a Querydsl query type for InvOnt
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOnt extends EntityPathBase<InvOnt> {

    private static final long serialVersionUID = 783906086L;

    public static final QInvOnt invOnt = new QInvOnt("invOnt");

    public final StringPath category = createString("category");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final BooleanPath enablePw = createBoolean("enablePw");

    public final StringPath excCode = createString("excCode");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvOnt(String variable) {
        super(InvOnt.class, forVariable(variable));
    }

    public QInvOnt(Path<? extends InvOnt> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOnt(PathMetadata metadata) {
        super(InvOnt.class, metadata);
    }

}

