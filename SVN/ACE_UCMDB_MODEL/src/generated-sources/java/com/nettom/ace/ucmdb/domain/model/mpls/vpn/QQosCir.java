package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQosCir is a Querydsl query type for QosCir
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQosCir extends EntityPathBase<QosCir> {

    private static final long serialVersionUID = -910279314L;

    public static final QQosCir qosCir = new QQosCir("qosCir");

    public final NumberPath<Integer> cir = createNumber("cir", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath parentVpnId = createString("parentVpnId");

    public final StringPath peer = createString("peer");

    public final NumberPath<Integer> pir = createNumber("pir", Integer.class);

    public final StringPath qosProfile = createString("qosProfile");

    public final StringPath routerVpnInstanceID = createString("routerVpnInstanceID");

    public final StringPath versionId = createString("versionId");

    public QQosCir(String variable) {
        super(QosCir.class, forVariable(variable));
    }

    public QQosCir(Path<? extends QosCir> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQosCir(PathMetadata metadata) {
        super(QosCir.class, metadata);
    }

}

