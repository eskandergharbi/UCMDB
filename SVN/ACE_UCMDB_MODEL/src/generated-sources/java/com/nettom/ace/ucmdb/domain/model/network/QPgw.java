package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPgw is a Querydsl query type for Pgw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPgw extends EntityPathBase<Pgw> {

    private static final long serialVersionUID = -57089895L;

    public static final QPgw pgw = new QPgw("pgw");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> maxNbThroughput = createNumber("maxNbThroughput", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QPgw(String variable) {
        super(Pgw.class, forVariable(variable));
    }

    public QPgw(Path<? extends Pgw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPgw(PathMetadata metadata) {
        super(Pgw.class, metadata);
    }

}

