package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLambdaRoute is a Querydsl query type for LambdaRoute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLambdaRoute extends EntityPathBase<LambdaRoute> {

    private static final long serialVersionUID = -662987930L;

    public static final QLambdaRoute lambdaRoute = new QLambdaRoute("lambdaRoute");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final StringPath endLineInterface = createString("endLineInterface");

    public final StringPath endNodeId = createString("endNodeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath lambda = createString("lambda");

    public final EnumPath<LambdaRoute.LambdaMode> mode = createEnum("mode", LambdaRoute.LambdaMode.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath startLineInterface = createString("startLineInterface");

    public final StringPath startNodeId = createString("startNodeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QLambdaRoute(String variable) {
        super(LambdaRoute.class, forVariable(variable));
    }

    public QLambdaRoute(Path<? extends LambdaRoute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLambdaRoute(PathMetadata metadata) {
        super(LambdaRoute.class, metadata);
    }

}

