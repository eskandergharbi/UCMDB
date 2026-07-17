package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvXDSLSplitter is a Querydsl query type for InvXDSLSplitter
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvXDSLSplitter extends EntityPathBase<InvXDSLSplitter> {

    private static final long serialVersionUID = 345558139L;

    public static final QInvXDSLSplitter invXDSLSplitter = new QInvXDSLSplitter("invXDSLSplitter");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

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

    public QInvXDSLSplitter(String variable) {
        super(InvXDSLSplitter.class, forVariable(variable));
    }

    public QInvXDSLSplitter(Path<? extends InvXDSLSplitter> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvXDSLSplitter(PathMetadata metadata) {
        super(InvXDSLSplitter.class, metadata);
    }

}

