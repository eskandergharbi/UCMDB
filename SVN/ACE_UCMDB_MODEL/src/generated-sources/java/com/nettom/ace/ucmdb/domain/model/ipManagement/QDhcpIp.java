package com.nettom.ace.ucmdb.domain.model.ipManagement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDhcpIp is a Querydsl query type for DhcpIp
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDhcpIp extends EntityPathBase<DhcpIp> {

    private static final long serialVersionUID = -2081097515L;

    public static final QDhcpIp dhcpIp = new QDhcpIp("dhcpIp");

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

    public final StringPath ipAggBlock1 = createString("ipAggBlock1");

    public final StringPath ipAggBlock2 = createString("ipAggBlock2");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final StringPath serviceOrRegional = createString("serviceOrRegional");

    public final StringPath subnets = createString("subnets");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QDhcpIp(String variable) {
        super(DhcpIp.class, forVariable(variable));
    }

    public QDhcpIp(Path<? extends DhcpIp> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDhcpIp(PathMetadata metadata) {
        super(DhcpIp.class, metadata);
    }

}

