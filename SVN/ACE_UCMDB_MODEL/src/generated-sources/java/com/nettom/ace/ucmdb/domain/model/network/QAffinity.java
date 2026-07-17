package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAffinity is a Querydsl query type for Affinity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAffinity extends EntityPathBase<Affinity> {

    private static final long serialVersionUID = 48862607L;

    public static final QAffinity affinity = new QAffinity("affinity");

    public final StringPath adminGroup = createString("adminGroup");

    public final StringPath affinityId = createString("affinityId");

    public final StringPath bitMask = createString("bitMask");

    public final StringPath comment = createString("comment");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QAffinity(String variable) {
        super(Affinity.class, forVariable(variable));
    }

    public QAffinity(Path<? extends Affinity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAffinity(PathMetadata metadata) {
        super(Affinity.class, metadata);
    }

}

