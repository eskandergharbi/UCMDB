package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTrLinkE1Status is a Querydsl query type for InvTrLinkE1Status
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTrLinkE1Status extends EntityPathBase<InvTrLinkE1Status> {

    private static final long serialVersionUID = -1910200347L;

    public static final QInvTrLinkE1Status invTrLinkE1Status = new QInvTrLinkE1Status("invTrLinkE1Status");

    public final NumberPath<Integer> convertedToLan = createNumber("convertedToLan", Integer.class);

    public final NumberPath<Integer> defected = createNumber("defected", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Integer> reserved = createNumber("reserved", Integer.class);

    public final StringPath versionId = createString("versionId");

    public QInvTrLinkE1Status(String variable) {
        super(InvTrLinkE1Status.class, forVariable(variable));
    }

    public QInvTrLinkE1Status(Path<? extends InvTrLinkE1Status> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTrLinkE1Status(PathMetadata metadata) {
        super(InvTrLinkE1Status.class, metadata);
    }

}

