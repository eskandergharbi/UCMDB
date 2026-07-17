package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAdsl is a Querydsl query type for InvAdsl
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAdsl extends EntityPathBase<InvAdsl> {

    private static final long serialVersionUID = -1469141717L;

    public static final QInvAdsl invAdsl = new QInvAdsl("invAdsl");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath bras = createString("bras");

    public final StringPath brasSubInterface = createString("brasSubInterface");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> customerTelephoneNo = createNumber("customerTelephoneNo", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath msanIPAddress = createString("msanIPAddress");

    public final StringPath msanManagementIp = createString("msanManagementIp");

    public final StringPath msanName = createString("msanName");

    public final StringPath msanPort = createString("msanPort");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final NumberPath<Integer> serviceVlan = createNumber("serviceVlan", Integer.class);

    public final StringPath staticIP = createString("staticIP");

    public final StringPath staticIPAddress = createString("staticIPAddress");

    public final StringPath staticIpPrefix = createString("staticIpPrefix");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvAdsl(String variable) {
        super(InvAdsl.class, forVariable(variable));
    }

    public QInvAdsl(Path<? extends InvAdsl> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAdsl(PathMetadata metadata) {
        super(InvAdsl.class, metadata);
    }

}

