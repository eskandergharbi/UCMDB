package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTrLink is a Querydsl query type for InvTrLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTrLink extends EntityPathBase<InvTrLink> {

    private static final long serialVersionUID = 1754772295L;

    public static final QInvTrLink invTrLink = new QInvTrLink("invTrLink");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath board1Caption = createString("board1Caption");

    public final StringPath board2Caption = createString("board2Caption");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    public final StringPath changedBy = createString("changedBy");

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> e1Capacity = createNumber("e1Capacity", Long.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fromSite = createString("fromSite");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    public final StringPath nepstatusName = createString("nepstatusName");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath node1Name = createString("node1Name");

    public final StringPath node2Name = createString("node2Name");

    public final StringPath nodeInterface1Name = createString("nodeInterface1Name");

    public final StringPath nodeInterface2Name = createString("nodeInterface2Name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath requester = createString("requester");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath toSite = createString("toSite");

    public final StringPath typename = createString("typename");

    public final StringPath versionId = createString("versionId");

    public QInvTrLink(String variable) {
        super(InvTrLink.class, forVariable(variable));
    }

    public QInvTrLink(Path<? extends InvTrLink> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTrLink(PathMetadata metadata) {
        super(InvTrLink.class, metadata);
    }

}

