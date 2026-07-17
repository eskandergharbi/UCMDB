package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVPNFamily is a Querydsl query type for VPNFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVPNFamily extends EntityPathBase<VPNFamily> {

    private static final long serialVersionUID = 1326281278L;

    public static final QVPNFamily vPNFamily = new QVPNFamily("vPNFamily");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath commandLine = createString("commandLine");

    public final StringPath id = createString("id");

    public final StringPath versionId = createString("versionId");

    public QVPNFamily(String variable) {
        super(VPNFamily.class, forVariable(variable));
    }

    public QVPNFamily(Path<? extends VPNFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVPNFamily(PathMetadata metadata) {
        super(VPNFamily.class, metadata);
    }

}

