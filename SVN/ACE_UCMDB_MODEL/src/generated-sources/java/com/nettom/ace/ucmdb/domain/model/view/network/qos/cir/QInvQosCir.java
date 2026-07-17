package com.nettom.ace.ucmdb.domain.model.view.network.qos.cir;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvQosCir is a Querydsl query type for InvQosCir
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvQosCir extends EntityPathBase<InvQosCir> {

    private static final long serialVersionUID = -1253958293L;

    public static final QInvQosCir invQosCir = new QInvQosCir("invQosCir");

    public final NumberPath<Integer> cir = createNumber("cir", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath parentVpnId = createString("parentVpnId");

    public final StringPath peer = createString("peer");

    public final NumberPath<Integer> pir = createNumber("pir", Integer.class);

    public final StringPath qosProfile = createString("qosProfile");

    public final StringPath routerVpnInstanceID = createString("routerVpnInstanceID");

    public final StringPath versionId = createString("versionId");

    public QInvQosCir(String variable) {
        super(InvQosCir.class, forVariable(variable));
    }

    public QInvQosCir(Path<? extends InvQosCir> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvQosCir(PathMetadata metadata) {
        super(InvQosCir.class, metadata);
    }

}

