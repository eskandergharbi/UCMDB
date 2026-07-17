package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouteMap is a Querydsl query type for RouteMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouteMap extends EntityPathBase<RouteMap> {

    private static final long serialVersionUID = 878132711L;

    public static final QRouteMap routeMap = new QRouteMap("routeMap");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = createEnum("action", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction.class);

    public final BooleanPath auto = createBoolean("auto");

    public final StringPath commandLine = createString("commandLine");

    public final StringPath community = createString("community");

    public final ComparablePath<Character> costSign = createComparable("costSign", Character.class);

    public final EnumPath<RouteMap.RouteMapCostType> costType = createEnum("costType", RouteMap.RouteMapCostType.class);

    public final NumberPath<Long> costValue = createNumber("costValue", Long.class);

    public final EnumPath<RouteMap.RouteMapCriteria> criteria = createEnum("criteria", RouteMap.RouteMapCriteria.class);

    public final StringPath description = createString("description");

    public final StringPath dumpsScript = createString("dumpsScript");

    public final StringPath extendedCommunity = createString("extendedCommunity");

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final StringPath ip = createString("ip");

    public final NumberPath<Long> localPreference = createNumber("localPreference", Long.class);

    public final StringPath nextHopIp = createString("nextHopIp");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> preference = createNumber("preference", Integer.class);

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public QRouteMap(String variable) {
        super(RouteMap.class, forVariable(variable));
    }

    public QRouteMap(Path<? extends RouteMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouteMap(PathMetadata metadata) {
        super(RouteMap.class, metadata);
    }

}

