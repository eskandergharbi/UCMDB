package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvVsat is a Querydsl query type for InvVsat
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvVsat extends EntityPathBase<InvVsat> {

    private static final long serialVersionUID = -1468502241L;

    public static final QInvVsat invVsat = new QInvVsat("invVsat");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath docketNo = createString("docketNo");

    public final StringPath farEndSite = createString("farEndSite");

    public final StringPath id = createString("id");

    public final StringPath iduTypeId = createString("iduTypeId");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath satelliteCategoryName = createString("satelliteCategoryName");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvVsat(String variable) {
        super(InvVsat.class, forVariable(variable));
    }

    public QInvVsat(Path<? extends InvVsat> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvVsat(PathMetadata metadata) {
        super(InvVsat.class, metadata);
    }

}

