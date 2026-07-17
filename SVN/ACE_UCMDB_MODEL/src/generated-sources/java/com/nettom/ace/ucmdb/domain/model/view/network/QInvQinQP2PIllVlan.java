package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvQinQP2PIllVlan is a Querydsl query type for InvQinQP2PIllVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvQinQP2PIllVlan extends EntityPathBase<InvQinQP2PIllVlan> {

    private static final long serialVersionUID = -2001399096L;

    public static final QInvQinQP2PIllVlan invQinQP2PIllVlan = new QInvQinQP2PIllVlan("invQinQP2PIllVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNb = createString("accountNb");

    public final StringPath accountNbId = createString("accountNbId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bwId = createString("bwId");

    public final StringPath bwName = createString("bwName");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath connectionType = createString("connectionType");

    public final StringPath customer = createString("customer");

    public final StringPath customerName = createString("customerName");

    public final StringPath exchange = createString("exchange");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> importDate = createDateTime("importDate", java.time.LocalDateTime.class);

    public final StringPath importedBy = createString("importedBy");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath netStatus = createString("netStatus");

    public final NumberPath<Integer> outerVlan = createNumber("outerVlan", Integer.class);

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath serviceBandwidth = createString("serviceBandwidth");

    public final StringPath serviceBandwidthStatus = createString("serviceBandwidthStatus");

    public final StringPath serviceOuterId = createString("serviceOuterId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.vlan.OuterVlanType> serviceType = createEnum("serviceType", com.nettom.ace.ucmdb.domain.model.vlan.OuterVlanType.class);

    public final StringPath serviceVlan = createString("serviceVlan");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final DateTimePath<java.time.LocalDateTime> vlanCreatedDate = createDateTime("vlanCreatedDate", java.time.LocalDateTime.class);

    public QInvQinQP2PIllVlan(String variable) {
        super(InvQinQP2PIllVlan.class, forVariable(variable));
    }

    public QInvQinQP2PIllVlan(Path<? extends InvQinQP2PIllVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvQinQP2PIllVlan(PathMetadata metadata) {
        super(InvQinQP2PIllVlan.class, metadata);
    }

}

