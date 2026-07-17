package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLambdaPossibility is a Querydsl query type for LambdaPossibility
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLambdaPossibility extends EntityPathBase<LambdaPossibility> {

    private static final long serialVersionUID = -1871596272L;

    public static final QLambdaPossibility lambdaPossibility = new QLambdaPossibility("lambdaPossibility");

    public final BooleanPath bidirectional = createBoolean("bidirectional");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final EnumPath<LambdaPossibility.LambdaNature> nature = createEnum("nature", LambdaPossibility.LambdaNature.class);

    public QLambdaPossibility(String variable) {
        super(LambdaPossibility.class, forVariable(variable));
    }

    public QLambdaPossibility(Path<? extends LambdaPossibility> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLambdaPossibility(PathMetadata metadata) {
        super(LambdaPossibility.class, metadata);
    }

}

