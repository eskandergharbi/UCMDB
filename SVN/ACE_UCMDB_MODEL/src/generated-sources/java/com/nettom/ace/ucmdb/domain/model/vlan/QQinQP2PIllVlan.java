package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQinQP2PIllVlan is a Querydsl query type for QinQP2PIllVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQinQP2PIllVlan extends EntityPathBase<QinQP2PIllVlan> {

    private static final long serialVersionUID = 1552814141L;

    public static final QQinQP2PIllVlan qinQP2PIllVlan = new QQinQP2PIllVlan("qinQP2PIllVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath connectionType = createString("connectionType");

    public final DateTimePath<java.time.LocalDateTime> createdDate = createDateTime("createdDate", java.time.LocalDateTime.class);

    public final StringPath customer = createString("customer");

    public final StringPath exchange = createString("exchange");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath serviceBandwidth = createString("serviceBandwidth");

    public final StringPath serviceBandwidthStatus = createString("serviceBandwidthStatus");

    public final StringPath serviceVlan = createString("serviceVlan");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QQinQP2PIllVlan(String variable) {
        super(QinQP2PIllVlan.class, forVariable(variable));
    }

    public QQinQP2PIllVlan(Path<? extends QinQP2PIllVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQinQP2PIllVlan(PathMetadata metadata) {
        super(QinQP2PIllVlan.class, metadata);
    }

}

