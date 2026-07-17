package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouteMapIpPrefix is a Querydsl query type for RouteMapIpPrefix
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouteMapIpPrefix extends EntityPathBase<RouteMapIpPrefix> {

    private static final long serialVersionUID = 1483980192L;

    public static final QRouteMapIpPrefix routeMapIpPrefix = new QRouteMapIpPrefix("routeMapIpPrefix");

    public final StringPath id = createString("id");

    public final StringPath ipPrefixList = createString("ipPrefixList");

    public final StringPath routeMap = createString("routeMap");

    public final StringPath versionId = createString("versionId");

    public QRouteMapIpPrefix(String variable) {
        super(RouteMapIpPrefix.class, forVariable(variable));
    }

    public QRouteMapIpPrefix(Path<? extends RouteMapIpPrefix> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouteMapIpPrefix(PathMetadata metadata) {
        super(RouteMapIpPrefix.class, metadata);
    }

}

