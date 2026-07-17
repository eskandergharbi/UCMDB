package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUnicastAttributesFamily is a Querydsl query type for UnicastAttributesFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUnicastAttributesFamily extends EntityPathBase<UnicastAttributesFamily> {

    private static final long serialVersionUID = 750173232L;

    public static final QUnicastAttributesFamily unicastAttributesFamily = new QUnicastAttributesFamily("unicastAttributesFamily");

    public final BooleanPath activeRouteAdvertise = createBoolean("activeRouteAdvertise");

    public final BooleanPath autoFrr = createBoolean("autoFrr");

    public final EnumPath<VPNV4Family.BestRoute> bestRouteAlgorithm = createEnum("bestRouteAlgorithm", VPNV4Family.BestRoute.class);

    public final StringPath bgpId = createString("bgpId");

    public final StringPath clusterId = createString("clusterId");

    public final StringPath commandLine = createString("commandLine");

    public final NumberPath<Long> defaultLocalPreference = createNumber("defaultLocalPreference", Long.class);

    public final NumberPath<Long> defaultMed = createNumber("defaultMed", Long.class);

    public final BooleanPath defaultRoute = createBoolean("defaultRoute");

    public final StringPath filterPolicyExport = createString("filterPolicyExport");

    public final StringPath filterPolicyImport = createString("filterPolicyImport");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> lookup = createNumber("lookup", Integer.class);

    public final StringPath nexthopRecursive = createString("nexthopRecursive");

    public final StringPath preference = createString("preference");

    public final StringPath preferenceType = createString("preferenceType");

    public final NumberPath<Integer> processId = createNumber("processId", Integer.class);

    public final EnumPath<BGPRoutingProtocol.RoutingProtocolEnum> protocol = createEnum("protocol", BGPRoutingProtocol.RoutingProtocolEnum.class);

    public final StringPath versionId = createString("versionId");

    public QUnicastAttributesFamily(String variable) {
        super(UnicastAttributesFamily.class, forVariable(variable));
    }

    public QUnicastAttributesFamily(Path<? extends UnicastAttributesFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUnicastAttributesFamily(PathMetadata metadata) {
        super(UnicastAttributesFamily.class, metadata);
    }

}

