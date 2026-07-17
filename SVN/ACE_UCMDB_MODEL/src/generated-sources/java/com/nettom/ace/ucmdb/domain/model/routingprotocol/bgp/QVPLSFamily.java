package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVPLSFamily is a Querydsl query type for VPLSFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVPLSFamily extends EntityPathBase<VPLSFamily> {

    private static final long serialVersionUID = 1138053215L;

    public static final QVPLSFamily vPLSFamily = new QVPLSFamily("vPLSFamily");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath familyCommand = createString("familyCommand");

    public final StringPath id = createString("id");

    public final StringPath versionId = createString("versionId");

    public QVPLSFamily(String variable) {
        super(VPLSFamily.class, forVariable(variable));
    }

    public QVPLSFamily(Path<? extends VPLSFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVPLSFamily(PathMetadata metadata) {
        super(VPLSFamily.class, metadata);
    }

}

