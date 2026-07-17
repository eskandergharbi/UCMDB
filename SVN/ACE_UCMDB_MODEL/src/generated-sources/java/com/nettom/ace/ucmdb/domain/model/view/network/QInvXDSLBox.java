package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvXDSLBox is a Querydsl query type for InvXDSLBox
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvXDSLBox extends EntityPathBase<InvXDSLBox> {

    private static final long serialVersionUID = 801998743L;

    public static final QInvXDSLBox invXDSLBox = new QInvXDSLBox("invXDSLBox");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final BooleanPath enablePw = createBoolean("enablePw");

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

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public final StringPath xdslBoxTypeId = createString("xdslBoxTypeId");

    public QInvXDSLBox(String variable) {
        super(InvXDSLBox.class, forVariable(variable));
    }

    public QInvXDSLBox(Path<? extends InvXDSLBox> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvXDSLBox(PathMetadata metadata) {
        super(InvXDSLBox.class, metadata);
    }

}

