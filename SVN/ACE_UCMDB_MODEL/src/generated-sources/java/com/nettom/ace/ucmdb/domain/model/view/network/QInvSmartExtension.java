package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSmartExtension is a Querydsl query type for InvSmartExtension
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSmartExtension extends EntityPathBase<InvSmartExtension> {

    private static final long serialVersionUID = 1097656613L;

    public static final QInvSmartExtension invSmartExtension = new QInvSmartExtension("invSmartExtension");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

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

    public final StringPath smartExtensionTypeId = createString("smartExtensionTypeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvSmartExtension(String variable) {
        super(InvSmartExtension.class, forVariable(variable));
    }

    public QInvSmartExtension(Path<? extends InvSmartExtension> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSmartExtension(PathMetadata metadata) {
        super(InvSmartExtension.class, metadata);
    }

}

