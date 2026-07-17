package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDistributionFrameConnectivity is a Querydsl query type for InvDistributionFrameConnectivity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDistributionFrameConnectivity extends EntityPathBase<InvDistributionFrameConnectivity> {

    private static final long serialVersionUID = 1080611089L;

    public static final QInvDistributionFrameConnectivity invDistributionFrameConnectivity = new QInvDistributionFrameConnectivity("invDistributionFrameConnectivity");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath versionId = createString("versionId");

    public QInvDistributionFrameConnectivity(String variable) {
        super(InvDistributionFrameConnectivity.class, forVariable(variable));
    }

    public QInvDistributionFrameConnectivity(Path<? extends InvDistributionFrameConnectivity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDistributionFrameConnectivity(PathMetadata metadata) {
        super(InvDistributionFrameConnectivity.class, metadata);
    }

}

