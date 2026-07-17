package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDdf is a Querydsl query type for InvDdf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDdf extends EntityPathBase<InvDdf> {

    private static final long serialVersionUID = 783895191L;

    public static final QInvDdf invDdf = new QInvDdf("invDdf");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath versionId = createString("versionId");

    public QInvDdf(String variable) {
        super(InvDdf.class, forVariable(variable));
    }

    public QInvDdf(Path<? extends InvDdf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDdf(PathMetadata metadata) {
        super(InvDdf.class, metadata);
    }

}

