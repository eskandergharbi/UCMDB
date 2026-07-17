package com.nettom.ace.ucmdb.domain.model.network.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QNetworkView is a Querydsl query type for NetworkView
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkView extends EntityPathBase<NetworkView> {

    private static final long serialVersionUID = -960963247L;

    public static final QNetworkView networkView = new QNetworkView("networkView");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final ArrayPath<byte[], Byte> diagramData = createArray("diagramData", byte[].class);

    public final SetPath<NetworkViewElement, QNetworkViewElement> elements = this.<NetworkViewElement, QNetworkViewElement>createSet("elements", NetworkViewElement.class, QNetworkViewElement.class, PathInits.DIRECT2);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final SetPath<LogicalViewLayer, QLogicalViewLayer> layers = this.<LogicalViewLayer, QLogicalViewLayer>createSet("layers", LogicalViewLayer.class, QLogicalViewLayer.class, PathInits.DIRECT2);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<NetworkView.NetworkViewType> networkViewType = createEnum("networkViewType", NetworkView.NetworkViewType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QNetworkView(String variable) {
        super(NetworkView.class, forVariable(variable));
    }

    public QNetworkView(Path<? extends NetworkView> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetworkView(PathMetadata metadata) {
        super(NetworkView.class, metadata);
    }

}

