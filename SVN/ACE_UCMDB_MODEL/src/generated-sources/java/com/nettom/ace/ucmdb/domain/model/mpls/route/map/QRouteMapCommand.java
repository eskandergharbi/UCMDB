package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouteMapCommand is a Querydsl query type for RouteMapCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouteMapCommand extends EntityPathBase<RouteMapCommand> {

    private static final long serialVersionUID = -1954015388L;

    public static final QRouteMapCommand routeMapCommand = new QRouteMapCommand("routeMapCommand");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath attribute = createString("attribute");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath command = createString("command");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath routeMapId = createString("routeMapId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QRouteMapCommand(String variable) {
        super(RouteMapCommand.class, forVariable(variable));
    }

    public QRouteMapCommand(Path<? extends RouteMapCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouteMapCommand(PathMetadata metadata) {
        super(RouteMapCommand.class, metadata);
    }

}

