package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouteMapAccessList is a Querydsl query type for RouteMapAccessList
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouteMapAccessList extends EntityPathBase<RouteMapAccessList> {

    private static final long serialVersionUID = -12014231L;

    public static final QRouteMapAccessList routeMapAccessList = new QRouteMapAccessList("routeMapAccessList");

    public final StringPath accessList = createString("accessList");

    public final StringPath id = createString("id");

    public final StringPath routeMap = createString("routeMap");

    public final StringPath versionId = createString("versionId");

    public QRouteMapAccessList(String variable) {
        super(RouteMapAccessList.class, forVariable(variable));
    }

    public QRouteMapAccessList(Path<? extends RouteMapAccessList> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouteMapAccessList(PathMetadata metadata) {
        super(RouteMapAccessList.class, metadata);
    }

}

