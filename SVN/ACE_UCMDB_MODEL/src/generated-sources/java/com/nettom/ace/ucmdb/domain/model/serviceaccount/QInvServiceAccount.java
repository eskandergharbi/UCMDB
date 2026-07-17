package com.nettom.ace.ucmdb.domain.model.serviceaccount;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvServiceAccount is a Querydsl query type for InvServiceAccount
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvServiceAccount extends EntityPathBase<InvServiceAccount> {

    private static final long serialVersionUID = 78202842L;

    public static final QInvServiceAccount invServiceAccount = new QInvServiceAccount("invServiceAccount");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNumber = createString("accountNumber");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bandwidth = createString("bandwidth");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.view.CustomerCategory> customerCategory = createEnum("customerCategory", com.nettom.ace.ucmdb.domain.model.view.CustomerCategory.class);

    public final StringPath customerId = createString("customerId");

    public final StringPath customerName = createString("customerName");

    public final StringPath customersId = createString("customersId");

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath externalId = createString("externalId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath serviceType = createString("serviceType");

    public final StringPath serviceTypeId = createString("serviceTypeId");

    public final StringPath serviceTypeSlaId = createString("serviceTypeSlaId");

    public final StringPath slaCategory = createString("slaCategory");

    public final StringPath slaId = createString("slaId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvServiceAccount(String variable) {
        super(InvServiceAccount.class, forVariable(variable));
    }

    public QInvServiceAccount(Path<? extends InvServiceAccount> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvServiceAccount(PathMetadata metadata) {
        super(InvServiceAccount.class, metadata);
    }

}

