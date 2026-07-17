package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVPLSAttributesFamily is a Querydsl query type for VPLSAttributesFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVPLSAttributesFamily extends EntityPathBase<VPLSAttributesFamily> {

    private static final long serialVersionUID = 1654491862L;

    public static final QVPLSAttributesFamily vPLSAttributesFamily = new QVPLSAttributesFamily("vPLSAttributesFamily");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath clusterId = createString("clusterId");

    public final StringPath commandLine = createString("commandLine");

    public final StringPath extcommFilterName = createString("extcommFilterName");

    public final NumberPath<Long> extcommFilterNumber = createNumber("extcommFilterNumber", Long.class);

    public final StringPath id = createString("id");

    public final BooleanPath policyVpnTarget = createBoolean("policyVpnTarget");

    public final StringPath versionId = createString("versionId");

    public QVPLSAttributesFamily(String variable) {
        super(VPLSAttributesFamily.class, forVariable(variable));
    }

    public QVPLSAttributesFamily(Path<? extends VPLSAttributesFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVPLSAttributesFamily(PathMetadata metadata) {
        super(VPLSAttributesFamily.class, metadata);
    }

}

