package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLambdaRouteHop is a Querydsl query type for LambdaRouteHop
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLambdaRouteHop extends EntityPathBase<LambdaRouteHop> {

    private static final long serialVersionUID = 1481244419L;

    public static final QLambdaRouteHop lambdaRouteHop = new QLambdaRouteHop("lambdaRouteHop");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final EnumPath<LambdaPossibility.LambdaDirection> direction = createEnum("direction", LambdaPossibility.LambdaDirection.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnRoute = createNumber("indexOnRoute", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interface1Key = createString("interface1Key");

    public final StringPath interface2Key = createString("interface2Key");

    public final BooleanPath isHopDefected = createBoolean("isHopDefected");

    public final BooleanPath isHopLink = createBoolean("isHopLink");

    public final StringPath lambdaPossibilityId = createString("lambdaPossibilityId");

    public final StringPath lambdaRouteId = createString("lambdaRouteId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath node1Id = createString("node1Id");

    public final StringPath node2Id = createString("node2Id");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QLambdaRouteHop(String variable) {
        super(LambdaRouteHop.class, forVariable(variable));
    }

    public QLambdaRouteHop(Path<? extends LambdaRouteHop> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLambdaRouteHop(PathMetadata metadata) {
        super(LambdaRouteHop.class, metadata);
    }

}

