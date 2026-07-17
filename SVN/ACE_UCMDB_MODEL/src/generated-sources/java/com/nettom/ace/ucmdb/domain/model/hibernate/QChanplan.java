package com.nettom.ace.ucmdb.domain.model.hibernate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QChanplan is a Querydsl query type for Chanplan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QChanplan extends EntityPathBase<Chanplan> {

    private static final long serialVersionUID = 709817982L;

    public static final QChanplan chanplan = new QChanplan("chanplan");

    public final StringPath chplanidx = createString("chplanidx");

    public final StringPath dataset = createString("dataset");

    public final StringPath name = createString("name");

    public final StringPath owner = createString("owner");

    public final StringPath version = createString("version");

    public QChanplan(String variable) {
        super(Chanplan.class, forVariable(variable));
    }

    public QChanplan(Path<? extends Chanplan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QChanplan(PathMetadata metadata) {
        super(Chanplan.class, metadata);
    }

}

