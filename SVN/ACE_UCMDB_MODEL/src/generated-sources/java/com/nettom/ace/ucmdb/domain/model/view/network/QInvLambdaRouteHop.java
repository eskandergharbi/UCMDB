package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvLambdaRouteHop is a Querydsl query type for InvLambdaRouteHop
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvLambdaRouteHop extends EntityPathBase<InvLambdaRouteHop> {

    private static final long serialVersionUID = -1898632490L;

    public static final QInvLambdaRouteHop invLambdaRouteHop = new QInvLambdaRouteHop("invLambdaRouteHop");

    public final StringPath board1 = createString("board1");

    public final StringPath board2 = createString("board2");

    public final StringPath endLineInterface = createString("endLineInterface");

    public final StringPath endSiteName = createString("endSiteName");

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnRoute = createNumber("indexOnRoute", Integer.class);

    public final BooleanPath isHopDefected = createBoolean("isHopDefected");

    public final StringPath lambda = createString("lambda");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection> lambdaDirection = createEnum("lambdaDirection", com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection.class);

    public final StringPath lambdaMode = createString("lambdaMode");

    public final StringPath lambdaRouteId = createString("lambdaRouteId");

    public final StringPath linkId = createString("linkId");

    public final StringPath linkName = createString("linkName");

    public final StringPath name = createString("name");

    public final StringPath node1 = createString("node1");

    public final StringPath node2 = createString("node2");

    public final StringPath nodeInterface1 = createString("nodeInterface1");

    public final StringPath nodeInterface2 = createString("nodeInterface2");

    public final NumberPath<Integer> slot1 = createNumber("slot1", Integer.class);

    public final NumberPath<Integer> slot2 = createNumber("slot2", Integer.class);

    public final StringPath startLineInterface = createString("startLineInterface");

    public final StringPath startSiteName = createString("startSiteName");

    public final StringPath versionId = createString("versionId");

    public QInvLambdaRouteHop(String variable) {
        super(InvLambdaRouteHop.class, forVariable(variable));
    }

    public QInvLambdaRouteHop(Path<? extends InvLambdaRouteHop> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvLambdaRouteHop(PathMetadata metadata) {
        super(InvLambdaRouteHop.class, metadata);
    }

}

