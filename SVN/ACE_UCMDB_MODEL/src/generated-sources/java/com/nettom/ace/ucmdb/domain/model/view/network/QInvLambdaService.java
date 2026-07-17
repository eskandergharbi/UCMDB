package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvLambdaService is a Querydsl query type for InvLambdaService
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvLambdaService extends EntityPathBase<InvLambdaService> {

    private static final long serialVersionUID = -571119009L;

    public static final QInvLambdaService invLambdaService = new QInvLambdaService("invLambdaService");

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final StringPath endNodeName = createString("endNodeName");

    public final StringPath id = createString("id");

    public final StringPath lambda = createString("lambda");

    public final StringPath name = createString("name");

    public final StringPath startNodeName = createString("startNodeName");

    public final StringPath versionId = createString("versionId");

    public QInvLambdaService(String variable) {
        super(InvLambdaService.class, forVariable(variable));
    }

    public QInvLambdaService(Path<? extends InvLambdaService> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvLambdaService(PathMetadata metadata) {
        super(InvLambdaService.class, metadata);
    }

}

