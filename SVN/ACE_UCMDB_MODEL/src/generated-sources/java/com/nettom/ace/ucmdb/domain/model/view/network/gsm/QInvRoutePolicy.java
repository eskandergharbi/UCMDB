package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRoutePolicy is a Querydsl query type for InvRoutePolicy
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRoutePolicy extends EntityPathBase<InvRoutePolicy> {

    private static final long serialVersionUID = 1937211929L;

    public static final QInvRoutePolicy invRoutePolicy = new QInvRoutePolicy("invRoutePolicy");

    public final StringPath accessListIdentifiers = createString("accessListIdentifiers");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = createEnum("action", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction.class);

    public final StringPath community = createString("community");

    public final ComparablePath<Character> costSign = createComparable("costSign", Character.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCostType> costType = createEnum("costType", com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCostType.class);

    public final NumberPath<Long> costValue = createNumber("costValue", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCriteria> criteria = createEnum("criteria", com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCriteria.class);

    public final StringPath description = createString("description");

    public final StringPath extendedCommunity = createString("extendedCommunity");

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final StringPath ip = createString("ip");

    public final StringPath ipPrefListNames = createString("ipPrefListNames");

    public final NumberPath<Long> localPreference = createNumber("localPreference", Long.class);

    public final StringPath nextHopIp = createString("nextHopIp");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> preference = createNumber("preference", Integer.class);

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public QInvRoutePolicy(String variable) {
        super(InvRoutePolicy.class, forVariable(variable));
    }

    public QInvRoutePolicy(Path<? extends InvRoutePolicy> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRoutePolicy(PathMetadata metadata) {
        super(InvRoutePolicy.class, metadata);
    }

}

