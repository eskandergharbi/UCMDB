package com.nettom.ace.ucmdb.domain.model.mpls.cloud;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCloud is a Querydsl query type for Cloud
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCloud extends EntityPathBase<Cloud> {

    private static final long serialVersionUID = 1866203167L;

    public static final QCloud cloud = new QCloud("cloud");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath versionId = createString("versionId");

    public QCloud(String variable) {
        super(Cloud.class, forVariable(variable));
    }

    public QCloud(Path<? extends Cloud> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCloud(PathMetadata metadata) {
        super(Cloud.class, metadata);
    }

}

