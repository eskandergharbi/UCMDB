package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNetworkElementConnection is a Querydsl query type for NetworkElementConnection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkElementConnection extends EntityPathBase<NetworkElementConnection> {

    private static final long serialVersionUID = 1398240467L;

    public static final QNetworkElementConnection networkElementConnection = new QNetworkElementConnection("networkElementConnection");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath destinationElement = createString("destinationElement");

    public final StringPath destinationType = createString("destinationType");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath sourceElement = createString("sourceElement");

    public final StringPath sourceType = createString("sourceType");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QNetworkElementConnection(String variable) {
        super(NetworkElementConnection.class, forVariable(variable));
    }

    public QNetworkElementConnection(Path<? extends NetworkElementConnection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetworkElementConnection(PathMetadata metadata) {
        super(NetworkElementConnection.class, metadata);
    }

}

