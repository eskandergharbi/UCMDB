package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAutoDeducedRing is a Querydsl query type for InvAutoDeducedRing
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAutoDeducedRing extends EntityPathBase<InvAutoDeducedRing> {

    private static final long serialVersionUID = 1025817730L;

    public static final QInvAutoDeducedRing invAutoDeducedRing = new QInvAutoDeducedRing("invAutoDeducedRing");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath e1Capacity = createString("e1Capacity");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath lanCapacity = createString("lanCapacity");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath node1 = createString("node1");

    public final StringPath node2 = createString("node2");

    public final StringPath objectId = createString("objectId");

    public final StringPath trafficId = createString("trafficId");

    public final StringPath trafficName = createString("trafficName");

    public final NumberPath<Long> trafficType = createNumber("trafficType", Long.class);

    public final StringPath transmissionLink = createString("transmissionLink");

    public final StringPath trlinkId = createString("trlinkId");

    public final StringPath versionId = createString("versionId");

    public QInvAutoDeducedRing(String variable) {
        super(InvAutoDeducedRing.class, forVariable(variable));
    }

    public QInvAutoDeducedRing(Path<? extends InvAutoDeducedRing> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAutoDeducedRing(PathMetadata metadata) {
        super(InvAutoDeducedRing.class, metadata);
    }

}

