package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceAccount is a Querydsl query type for ServiceAccount
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceAccount extends EntityPathBase<ServiceAccount> {

    private static final long serialVersionUID = -686852366L;

    public static final QServiceAccount serviceAccount = new QServiceAccount("serviceAccount");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNumber = createString("accountNumber");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bandwidth = createString("bandwidth");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customerId = createString("customerId");

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath externalId = createString("externalId");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath serviceTypeConfigurationId = createString("serviceTypeConfigurationId");

    public final StringPath slaConfigurationId = createString("slaConfigurationId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QServiceAccount(String variable) {
        super(ServiceAccount.class, forVariable(variable));
    }

    public QServiceAccount(Path<? extends ServiceAccount> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceAccount(PathMetadata metadata) {
        super(ServiceAccount.class, metadata);
    }

}

