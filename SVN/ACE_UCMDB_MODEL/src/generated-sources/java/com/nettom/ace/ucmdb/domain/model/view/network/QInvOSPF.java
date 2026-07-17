package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOSPF is a Querydsl query type for InvOSPF
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOSPF extends EntityPathBase<InvOSPF> {

    private static final long serialVersionUID = -1468742103L;

    public static final QInvOSPF invOSPF = new QInvOSPF("invOSPF");

    public final StringPath id = createString("id");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Integer> ospfCost = createNumber("ospfCost", Integer.class);

    public final BooleanPath ospfIdpSync = createBoolean("ospfIdpSync");

    public final StringPath ospfkeyChainName = createString("ospfkeyChainName");

    public final NumberPath<Integer> ospfKeyId = createNumber("ospfKeyId", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf.OspfMode> ospfMode = createEnum("ospfMode", com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf.OspfMode.class);

    public final StringPath ospfTextType = createString("ospfTextType");

    public final NumberPath<Integer> ospfTimerDead = createNumber("ospfTimerDead", Integer.class);

    public final NumberPath<Integer> ospfTimerHello = createNumber("ospfTimerHello", Integer.class);

    public final NumberPath<Integer> ospfTimerLdpSync = createNumber("ospfTimerLdpSync", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType> ospfType = createEnum("ospfType", com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType.class);

    public final NumberPath<Integer> processId = createNumber("processId", Integer.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath versionId = createString("versionId");

    public QInvOSPF(String variable) {
        super(InvOSPF.class, forVariable(variable));
    }

    public QInvOSPF(Path<? extends InvOSPF> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOSPF(PathMetadata metadata) {
        super(InvOSPF.class, metadata);
    }

}

