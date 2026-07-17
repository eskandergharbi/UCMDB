package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceTrail is a Querydsl query type for ServiceTrail
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceTrail extends EntityPathBase<ServiceTrail> {

    private static final long serialVersionUID = 843187512L;

    public static final QServiceTrail serviceTrail = new QServiceTrail("serviceTrail");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath ontConnectivityStatus = createString("ontConnectivityStatus");

    public final StringPath request = createString("request");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType> serviceType = createEnum("serviceType", com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subscriber = createString("subscriber");

    public final StringPath tid = createString("tid");

    public final StringPath trailLabel = createString("trailLabel");

    public final StringPath versionId = createString("versionId");

    public final StringPath woNo = createString("woNo");

    public QServiceTrail(String variable) {
        super(ServiceTrail.class, forVariable(variable));
    }

    public QServiceTrail(Path<? extends ServiceTrail> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceTrail(PathMetadata metadata) {
        super(ServiceTrail.class, metadata);
    }

}

