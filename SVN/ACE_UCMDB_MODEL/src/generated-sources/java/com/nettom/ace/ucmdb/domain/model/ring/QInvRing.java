package com.nettom.ace.ucmdb.domain.model.ring;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRing is a Querydsl query type for InvRing
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRing extends EntityPathBase<InvRing> {

    private static final long serialVersionUID = 988229610L;

    public static final QInvRing invRing = new QInvRing("invRing");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath versionId = createString("versionId");

    public QInvRing(String variable) {
        super(InvRing.class, forVariable(variable));
    }

    public QInvRing(Path<? extends InvRing> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRing(PathMetadata metadata) {
        super(InvRing.class, metadata);
    }

}

