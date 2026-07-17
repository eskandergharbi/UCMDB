package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFollowed is a Querydsl query type for Followed
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QFollowed extends EntityPathBase<Followed> {

    private static final long serialVersionUID = 406443959L;

    public static final QFollowed followed = new QFollowed("followed");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath netStatus = createString("netStatus");

    public final StringPath subNetStatus = createString("subNetStatus");

    public QFollowed(String variable) {
        super(Followed.class, forVariable(variable));
    }

    public QFollowed(Path<? extends Followed> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFollowed(PathMetadata metadata) {
        super(Followed.class, metadata);
    }

}

