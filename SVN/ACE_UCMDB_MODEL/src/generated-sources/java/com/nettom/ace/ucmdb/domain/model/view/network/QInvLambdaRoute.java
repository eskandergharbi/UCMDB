package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvLambdaRoute is a Querydsl query type for InvLambdaRoute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvLambdaRoute extends EntityPathBase<InvLambdaRoute> {

    private static final long serialVersionUID = -1833617293L;

    public static final QInvLambdaRoute invLambdaRoute = new QInvLambdaRoute("invLambdaRoute");

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final StringPath endNodeName = createString("endNodeName");

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute.LambdaMode> lambdaMode = createEnum("lambdaMode", com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute.LambdaMode.class);

    public final StringPath name = createString("name");

    public final StringPath startNodeName = createString("startNodeName");

    public final StringPath versionId = createString("versionId");

    public QInvLambdaRoute(String variable) {
        super(InvLambdaRoute.class, forVariable(variable));
    }

    public QInvLambdaRoute(Path<? extends InvLambdaRoute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvLambdaRoute(PathMetadata metadata) {
        super(InvLambdaRoute.class, metadata);
    }

}

