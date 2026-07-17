package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvISIS is a Querydsl query type for InvISIS
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvISIS extends EntityPathBase<InvISIS> {

    private static final long serialVersionUID = -1468921053L;

    public static final QInvISIS invISIS = new QInvISIS("invISIS");

    public final StringPath circuitType = createString("circuitType");

    public final NumberPath<Integer> cost = createNumber("cost", Integer.class);

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> isisLevel = createEnum("isisLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Integer> processId = createNumber("processId", Integer.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath timerHello = createString("timerHello");

    public final StringPath timerHoldingMultiplier = createString("timerHoldingMultiplier");

    public final StringPath timerLdpCost = createString("timerLdpCost");

    public final StringPath versionId = createString("versionId");

    public QInvISIS(String variable) {
        super(InvISIS.class, forVariable(variable));
    }

    public QInvISIS(Path<? extends InvISIS> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvISIS(PathMetadata metadata) {
        super(InvISIS.class, metadata);
    }

}

