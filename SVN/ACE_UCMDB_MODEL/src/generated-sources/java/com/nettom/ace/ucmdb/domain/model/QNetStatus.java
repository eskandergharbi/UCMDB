package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNetStatus is a Querydsl query type for NetStatus
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetStatus extends EntityPathBase<NetStatus> {

    private static final long serialVersionUID = -14796504L;

    public static final QNetStatus netStatus = new QNetStatus("netStatus");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QNetStatus(String variable) {
        super(NetStatus.class, forVariable(variable));
    }

    public QNetStatus(Path<? extends NetStatus> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetStatus(PathMetadata metadata) {
        super(NetStatus.class, metadata);
    }

}

