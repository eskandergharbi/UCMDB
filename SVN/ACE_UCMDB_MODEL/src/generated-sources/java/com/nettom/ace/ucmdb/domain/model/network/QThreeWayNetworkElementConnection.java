package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeWayNetworkElementConnection is a Querydsl query type for ThreeWayNetworkElementConnection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeWayNetworkElementConnection extends EntityPathBase<ThreeWayNetworkElementConnection> {

    private static final long serialVersionUID = -870736028L;

    public static final QThreeWayNetworkElementConnection threeWayNetworkElementConnection = new QThreeWayNetworkElementConnection("threeWayNetworkElementConnection");

    public final QNetworkElementConnection _super = new QNetworkElementConnection(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> connectionOrder = createNumber("connectionOrder", Long.class);

    //inherited
    public final StringPath destinationElement = _super.destinationElement;

    public final StringPath destinationElement2 = createString("destinationElement2");

    //inherited
    public final StringPath destinationType = _super.destinationType;

    public final StringPath destinationType2 = createString("destinationType2");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final StringPath sourceElement = _super.sourceElement;

    //inherited
    public final StringPath sourceType = _super.sourceType;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QThreeWayNetworkElementConnection(String variable) {
        super(ThreeWayNetworkElementConnection.class, forVariable(variable));
    }

    public QThreeWayNetworkElementConnection(Path<? extends ThreeWayNetworkElementConnection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeWayNetworkElementConnection(PathMetadata metadata) {
        super(ThreeWayNetworkElementConnection.class, metadata);
    }

}

