package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QL2VPNFamily is a Querydsl query type for L2VPNFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QL2VPNFamily extends EntityPathBase<L2VPNFamily> {

    private static final long serialVersionUID = -792004072L;

    public static final QL2VPNFamily l2VPNFamily = new QL2VPNFamily("l2VPNFamily");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath familyCommand = createString("familyCommand");

    public final StringPath id = createString("id");

    public final StringPath versionId = createString("versionId");

    public QL2VPNFamily(String variable) {
        super(L2VPNFamily.class, forVariable(variable));
    }

    public QL2VPNFamily(Path<? extends L2VPNFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QL2VPNFamily(PathMetadata metadata) {
        super(L2VPNFamily.class, metadata);
    }

}

