package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDhcpIp is a Querydsl query type for InvDhcpIp
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDhcpIp extends EntityPathBase<InvDhcpIp> {

    private static final long serialVersionUID = 1288161447L;

    public static final QInvDhcpIp invDhcpIp = new QInvDhcpIp("invDhcpIp");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath ipAggAddress1 = createString("ipAggAddress1");

    public final StringPath ipAggAddress2 = createString("ipAggAddress2");

    public final StringPath ipAggBlock1 = createString("ipAggBlock1");

    public final StringPath ipAggBlock2 = createString("ipAggBlock2");

    public final StringPath ipAggPrefix1 = createString("ipAggPrefix1");

    public final StringPath ipAggPrefix2 = createString("ipAggPrefix2");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final StringPath serviceOrRegional = createString("serviceOrRegional");

    public final StringPath subnets = createString("subnets");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvDhcpIp(String variable) {
        super(InvDhcpIp.class, forVariable(variable));
    }

    public QInvDhcpIp(Path<? extends InvDhcpIp> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDhcpIp(PathMetadata metadata) {
        super(InvDhcpIp.class, metadata);
    }

}

