package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIfMatchRouteMapCommand is a Querydsl query type for IfMatchRouteMapCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIfMatchRouteMapCommand extends EntityPathBase<IfMatchRouteMapCommand> {

    private static final long serialVersionUID = 83584580L;

    public static final QIfMatchRouteMapCommand ifMatchRouteMapCommand = new QIfMatchRouteMapCommand("ifMatchRouteMapCommand");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final EnumPath<IfMatchRouteMapCommand.IfMatchCommand> ifMatchCommand = createEnum("ifMatchCommand", IfMatchRouteMapCommand.IfMatchCommand.class);

    public final StringPath parameter1 = createString("parameter1");

    public final StringPath parameter2 = createString("parameter2");

    public final StringPath routeMapId = createString("routeMapId");

    public QIfMatchRouteMapCommand(String variable) {
        super(IfMatchRouteMapCommand.class, forVariable(variable));
    }

    public QIfMatchRouteMapCommand(Path<? extends IfMatchRouteMapCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIfMatchRouteMapCommand(PathMetadata metadata) {
        super(IfMatchRouteMapCommand.class, metadata);
    }

}

