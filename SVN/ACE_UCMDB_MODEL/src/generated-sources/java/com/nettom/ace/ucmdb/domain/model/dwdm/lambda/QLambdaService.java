package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLambdaService is a Querydsl query type for LambdaService
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLambdaService extends EntityPathBase<LambdaService> {

    private static final long serialVersionUID = -877732718L;

    public static final QLambdaService lambdaService = new QLambdaService("lambdaService");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final StringPath droppedService = createString("droppedService");

    public final StringPath endInterClient = createString("endInterClient");

    public final StringPath endInterface = createString("endInterface");

    public final StringPath endInterLine = createString("endInterLine");

    public final StringPath endNodeId = createString("endNodeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath lambda = createString("lambda");

    public final StringPath lambdaRouteIds = createString("lambdaRouteIds");

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath startInterClient = createString("startInterClient");

    public final StringPath startInterface = createString("startInterface");

    public final StringPath startInterLine = createString("startInterLine");

    public final StringPath startNodeId = createString("startNodeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QLambdaService(String variable) {
        super(LambdaService.class, forVariable(variable));
    }

    public QLambdaService(Path<? extends LambdaService> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLambdaService(PathMetadata metadata) {
        super(LambdaService.class, metadata);
    }

}

