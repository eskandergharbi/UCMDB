package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMulticastFamily is a Querydsl query type for MulticastFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMulticastFamily extends EntityPathBase<MulticastFamily> {

    private static final long serialVersionUID = -19252798L;

    public static final QMulticastFamily multicastFamily = new QMulticastFamily("multicastFamily");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath familyCommand = createString("familyCommand");

    public final StringPath id = createString("id");

    public final StringPath versionId = createString("versionId");

    public QMulticastFamily(String variable) {
        super(MulticastFamily.class, forVariable(variable));
    }

    public QMulticastFamily(Path<? extends MulticastFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMulticastFamily(PathMetadata metadata) {
        super(MulticastFamily.class, metadata);
    }

}

