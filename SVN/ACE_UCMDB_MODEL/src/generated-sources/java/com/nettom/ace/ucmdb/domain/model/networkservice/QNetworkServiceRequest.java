package com.nettom.ace.ucmdb.domain.model.networkservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNetworkServiceRequest is a Querydsl query type for NetworkServiceRequest
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkServiceRequest extends EntityPathBase<NetworkServiceRequest> {

    private static final long serialVersionUID = -365427480L;

    public static final QNetworkServiceRequest networkServiceRequest = new QNetworkServiceRequest("networkServiceRequest");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath deletedBy = createString("deletedBy");

    public final DateTimePath<java.time.LocalDateTime> deletionDate = createDateTime("deletionDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isDeleted = createBoolean("isDeleted");

    public final StringPath letterRegNb = createString("letterRegNb");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkVendor = createString("networkVendor");

    public final StringPath refNb = createString("refNb");

    public final DateTimePath<java.time.LocalDateTime> requestDate = createDateTime("requestDate", java.time.LocalDateTime.class);

    public final StringPath requester = createString("requester");

    public final StringPath requestVia = createString("requestVia");

    public final DateTimePath<java.time.LocalDateTime> restoreDate = createDateTime("restoreDate", java.time.LocalDateTime.class);

    public final StringPath restoredBy = createString("restoredBy");

    public final StringPath subject = createString("subject");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology.class);

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Long> workOrderNb = createNumber("workOrderNb", Long.class);

    public QNetworkServiceRequest(String variable) {
        super(NetworkServiceRequest.class, forVariable(variable));
    }

    public QNetworkServiceRequest(Path<? extends NetworkServiceRequest> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetworkServiceRequest(PathMetadata metadata) {
        super(NetworkServiceRequest.class, metadata);
    }

}

