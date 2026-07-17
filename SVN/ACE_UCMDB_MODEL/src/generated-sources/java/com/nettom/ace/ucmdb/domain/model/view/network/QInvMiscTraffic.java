package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMiscTraffic is a Querydsl query type for InvMiscTraffic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMiscTraffic extends EntityPathBase<InvMiscTraffic> {

    private static final long serialVersionUID = 2060384546L;

    public static final QInvMiscTraffic invMiscTraffic = new QInvMiscTraffic("invMiscTraffic");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isLocked = createBoolean("isLocked");

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath versionId = createString("versionId");

    public QInvMiscTraffic(String variable) {
        super(InvMiscTraffic.class, forVariable(variable));
    }

    public QInvMiscTraffic(Path<? extends InvMiscTraffic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMiscTraffic(PathMetadata metadata) {
        super(InvMiscTraffic.class, metadata);
    }

}

