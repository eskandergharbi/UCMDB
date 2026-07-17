package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDot1QVlan is a Querydsl query type for Dot1QVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDot1QVlan extends EntityPathBase<Dot1QVlan> {

    private static final long serialVersionUID = -30919256L;

    public static final QDot1QVlan dot1QVlan = new QDot1QVlan("dot1QVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bandwidth = createString("bandwidth");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath connectionType = createString("connectionType");

    public final StringPath customer = createString("customer");

    public final NumberPath<Integer> customerVlan = createNumber("customerVlan", Integer.class);

    public final StringPath exchange = createString("exchange");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final EnumPath<VlanServiceType> serviceType = createEnum("serviceType", VlanServiceType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final DateTimePath<java.time.LocalDateTime> vlanCreatedDate = createDateTime("vlanCreatedDate", java.time.LocalDateTime.class);

    public QDot1QVlan(String variable) {
        super(Dot1QVlan.class, forVariable(variable));
    }

    public QDot1QVlan(Path<? extends Dot1QVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDot1QVlan(PathMetadata metadata) {
        super(Dot1QVlan.class, metadata);
    }

}

