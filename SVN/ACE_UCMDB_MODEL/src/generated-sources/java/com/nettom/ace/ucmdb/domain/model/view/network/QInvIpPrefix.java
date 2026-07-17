package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIpPrefix is a Querydsl query type for InvIpPrefix
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIpPrefix extends EntityPathBase<InvIpPrefix> {

    private static final long serialVersionUID = -934497656L;

    public static final QInvIpPrefix invIpPrefix = new QInvIpPrefix("invIpPrefix");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath detailPrefix = createString("detailPrefix");

    public final StringPath dialup = createString("dialup");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath freeSubnet = createString("freeSubnet");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath ip = createString("ip");

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath ipPrefix = createString("ipPrefix");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath proposalPrefix = createString("proposalPrefix");

    public final StringPath remark = createString("remark");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final DateTimePath<java.time.LocalDateTime> update = createDateTime("update", java.time.LocalDateTime.class);

    public final StringPath useful = createString("useful");

    public QInvIpPrefix(String variable) {
        super(InvIpPrefix.class, forVariable(variable));
    }

    public QInvIpPrefix(Path<? extends InvIpPrefix> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIpPrefix(PathMetadata metadata) {
        super(InvIpPrefix.class, metadata);
    }

}

