package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVPNV4Family is a Querydsl query type for VPNV4Family
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVPNV4Family extends EntityPathBase<VPNV4Family> {

    private static final long serialVersionUID = -1340684324L;

    public static final QVPNV4Family vPNV4Family = new QVPNV4Family("vPNV4Family");

    public final BooleanPath autFrr = createBoolean("autFrr");

    public final EnumPath<VPNV4Family.BestRoute> bestRoute = createEnum("bestRoute", VPNV4Family.BestRoute.class);

    public final StringPath bgpId = createString("bgpId");

    public final StringPath clusterId = createString("clusterId");

    public final StringPath commandLine = createString("commandLine");

    public final NumberPath<Long> defaultLocalPreference = createNumber("defaultLocalPreference", Long.class);

    public final NumberPath<Long> defaultMed = createNumber("defaultMed", Long.class);

    public final StringPath filterPolicyExport = createString("filterPolicyExport");

    public final StringPath filterPolicyImport = createString("filterPolicyImport");

    public final StringPath id = createString("id");

    public final StringPath nextHopRecursiveLookup = createString("nextHopRecursiveLookup");

    public final StringPath rrFilter = createString("rrFilter");

    public final StringPath versionId = createString("versionId");

    public final BooleanPath vpnTarget = createBoolean("vpnTarget");

    public QVPNV4Family(String variable) {
        super(VPNV4Family.class, forVariable(variable));
    }

    public QVPNV4Family(Path<? extends VPNV4Family> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVPNV4Family(PathMetadata metadata) {
        super(VPNV4Family.class, metadata);
    }

}

