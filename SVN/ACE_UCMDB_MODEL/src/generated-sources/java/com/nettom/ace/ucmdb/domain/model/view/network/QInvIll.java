package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIll is a Querydsl query type for InvIll
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIll extends EntityPathBase<InvIll> {

    private static final long serialVersionUID = 783900250L;

    public static final QInvIll invIll = new QInvIll("invIll");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNumber = createString("accountNumber");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customerIP = createString("customerIP");

    public final StringPath customerIpAddress = createString("customerIpAddress");

    public final StringPath customerIpPrefix = createString("customerIpPrefix");

    public final StringPath customerName = createString("customerName");

    public final DateTimePath<java.time.LocalDateTime> dateOfService = createDateTime("dateOfService", java.time.LocalDateTime.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fullName = createString("fullName");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkRouted = createString("networkRouted");

    public final StringPath omanTelIP = createString("omanTelIP");

    public final StringPath omanTelIPAddress = createString("omanTelIPAddress");

    public final StringPath omanTelIPPrefix = createString("omanTelIPPrefix");

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccountId = createString("serviceAccountId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvIll(String variable) {
        super(InvIll.class, forVariable(variable));
    }

    public QInvIll(Path<? extends InvIll> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIll(PathMetadata metadata) {
        super(InvIll.class, metadata);
    }

}

