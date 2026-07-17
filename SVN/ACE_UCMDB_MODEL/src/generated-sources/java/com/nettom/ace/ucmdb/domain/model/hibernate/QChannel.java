package com.nettom.ace.ucmdb.domain.model.hibernate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QChannel is a Querydsl query type for Channel
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QChannel extends EntityPathBase<Channel> {

    private static final long serialVersionUID = 1408368544L;

    public static final QChannel channel = new QChannel("channel");

    public final StringPath chanplan = createString("chanplan");

    public final NumberPath<java.math.BigDecimal> downfreq = createNumber("downfreq", java.math.BigDecimal.class);

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final NumberPath<java.math.BigDecimal> upfreq = createNumber("upfreq", java.math.BigDecimal.class);

    public QChannel(String variable) {
        super(Channel.class, forVariable(variable));
    }

    public QChannel(Path<? extends Channel> path) {
        super(path.getType(), path.getMetadata());
    }

    public QChannel(PathMetadata metadata) {
        super(Channel.class, metadata);
    }

}

