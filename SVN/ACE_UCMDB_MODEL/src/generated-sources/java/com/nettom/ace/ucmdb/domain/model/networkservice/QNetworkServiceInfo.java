package com.nettom.ace.ucmdb.domain.model.networkservice;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNetworkServiceInfo is a Querydsl query type for NetworkServiceInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkServiceInfo extends EntityPathBase<NetworkServiceInfo> {

    private static final long serialVersionUID = -50587403L;

    public static final QNetworkServiceInfo networkServiceInfo = new QNetworkServiceInfo("networkServiceInfo");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath backConnection = createString("backConnection");

    public final StringPath bandwidthId = createString("bandwidthId");

    public final StringPath bandwidthName = createString("bandwidthName");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customer = createString("customer");

    public final StringPath customerName = createString("customerName");

    public final StringPath deletedBy = createString("deletedBy");

    public final DateTimePath<java.time.LocalDateTime> deletionDate = createDateTime("deletionDate", java.time.LocalDateTime.class);

    public final StringPath externalBearerId = createString("externalBearerId");

    public final StringPath externalCircuitId = createString("externalCircuitId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isDeleted = createBoolean("isDeleted");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nmsRemark = createString("nmsRemark");

    public final StringPath nmsStatus = createString("nmsStatus");

    public final StringPath remark = createString("remark");

    public final DateTimePath<java.time.LocalDateTime> restoreDate = createDateTime("restoreDate", java.time.LocalDateTime.class);

    public final StringPath restoredBy = createString("restoredBy");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath serviceAccountNumber = createString("serviceAccountNumber");

    public final StringPath serviceName = createString("serviceName");

    public final StringPath serviceRequest = createString("serviceRequest");

    public final StringPath serviceTypeId = createString("serviceTypeId");

    public final StringPath serviceTypeName = createString("serviceTypeName");

    public final StringPath siteComment = createString("siteComment");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology.class);

    public final StringPath versionId = createString("versionId");

    public final DateTimePath<java.time.LocalDateTime> woCreationDate = createDateTime("woCreationDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> workOrderNb = createNumber("workOrderNb", Long.class);

    public QNetworkServiceInfo(String variable) {
        super(NetworkServiceInfo.class, forVariable(variable));
    }

    public QNetworkServiceInfo(Path<? extends NetworkServiceInfo> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetworkServiceInfo(PathMetadata metadata) {
        super(NetworkServiceInfo.class, metadata);
    }

}

