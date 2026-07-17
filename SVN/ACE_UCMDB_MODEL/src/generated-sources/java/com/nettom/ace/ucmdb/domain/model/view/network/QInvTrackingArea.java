package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTrackingArea is a Querydsl query type for InvTrackingArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTrackingArea extends EntityPathBase<InvTrackingArea> {

    private static final long serialVersionUID = -1290051501L;

    public static final QInvTrackingArea invTrackingArea = new QInvTrackingArea("invTrackingArea");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInvTrackingArea(String variable) {
        super(InvTrackingArea.class, forVariable(variable));
    }

    public QInvTrackingArea(Path<? extends InvTrackingArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTrackingArea(PathMetadata metadata) {
        super(InvTrackingArea.class, metadata);
    }

}

