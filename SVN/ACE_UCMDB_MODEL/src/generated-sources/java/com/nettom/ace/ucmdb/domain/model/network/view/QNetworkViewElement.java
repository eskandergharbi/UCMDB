package com.nettom.ace.ucmdb.domain.model.network.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QNetworkViewElement is a Querydsl query type for NetworkViewElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkViewElement extends EntityPathBase<NetworkViewElement> {

    private static final long serialVersionUID = -60855189L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QNetworkViewElement networkViewElement = new QNetworkViewElement("networkViewElement");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementId = createString("elementId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> elementType = createEnum("elementType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final QNetworkView networkView;

    public final StringPath nodeId = createString("nodeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Double> x = createNumber("x", Double.class);

    public final NumberPath<Double> y = createNumber("y", Double.class);

    public QNetworkViewElement(String variable) {
        this(NetworkViewElement.class, forVariable(variable), INITS);
    }

    public QNetworkViewElement(Path<? extends NetworkViewElement> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QNetworkViewElement(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QNetworkViewElement(PathMetadata metadata, PathInits inits) {
        this(NetworkViewElement.class, metadata, inits);
    }

    public QNetworkViewElement(Class<? extends NetworkViewElement> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.networkView = inits.isInitialized("networkView") ? new QNetworkView(forProperty("networkView")) : null;
    }

}

