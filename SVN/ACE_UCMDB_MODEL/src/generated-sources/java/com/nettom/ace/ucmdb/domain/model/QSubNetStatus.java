package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSubNetStatus is a Querydsl query type for SubNetStatus
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSubNetStatus extends EntityPathBase<SubNetStatus> {

    private static final long serialVersionUID = 1591800246L;

    public static final QSubNetStatus subNetStatus = new QSubNetStatus("subNetStatus");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QSubNetStatus(String variable) {
        super(SubNetStatus.class, forVariable(variable));
    }

    public QSubNetStatus(Path<? extends SubNetStatus> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSubNetStatus(PathMetadata metadata) {
        super(SubNetStatus.class, metadata);
    }

}

