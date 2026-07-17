package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDot1QVlan is a Querydsl query type for InvDot1QVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDot1QVlan extends EntityPathBase<InvDot1QVlan> {

    private static final long serialVersionUID = -194607043L;

    public static final QInvDot1QVlan invDot1QVlan = new QInvDot1QVlan("invDot1QVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bwId = createString("bwId");

    public final StringPath bwName = createString("bwName");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath connectionType = createString("connectionType");

    public final StringPath customerId = createString("customerId");

    public final StringPath customerName = createString("customerName");

    public final StringPath customerUniqId = createString("customerUniqId");

    public final NumberPath<Integer> customerVlan = createNumber("customerVlan", Integer.class);

    public final StringPath exchange = createString("exchange");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath netStatus = createString("netStatus");

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccountId = createString("serviceAccountId");

    public final StringPath serviceAccountNumber = createString("serviceAccountNumber");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.vlan.VlanServiceType> serviceType = createEnum("serviceType", com.nettom.ace.ucmdb.domain.model.vlan.VlanServiceType.class);

    public final StringPath statusName = createString("statusName");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final DateTimePath<java.time.LocalDateTime> vlanCreatedDate = createDateTime("vlanCreatedDate", java.time.LocalDateTime.class);

    public QInvDot1QVlan(String variable) {
        super(InvDot1QVlan.class, forVariable(variable));
    }

    public QInvDot1QVlan(Path<? extends InvDot1QVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDot1QVlan(PathMetadata metadata) {
        super(InvDot1QVlan.class, metadata);
    }

}

