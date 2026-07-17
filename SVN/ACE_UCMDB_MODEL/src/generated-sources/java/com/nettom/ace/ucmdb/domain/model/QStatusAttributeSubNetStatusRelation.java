package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QStatusAttributeSubNetStatusRelation is a Querydsl query type for StatusAttributeSubNetStatusRelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QStatusAttributeSubNetStatusRelation extends EntityPathBase<StatusAttributeSubNetStatusRelation> {

    private static final long serialVersionUID = 33436302L;

    public static final QStatusAttributeSubNetStatusRelation statusAttributeSubNetStatusRelation = new QStatusAttributeSubNetStatusRelation("statusAttributeSubNetStatusRelation");

    public final StringPath nepStatusAttributeId = createString("nepStatusAttributeId");

    public final StringPath subNetStatusId = createString("subNetStatusId");

    public QStatusAttributeSubNetStatusRelation(String variable) {
        super(StatusAttributeSubNetStatusRelation.class, forVariable(variable));
    }

    public QStatusAttributeSubNetStatusRelation(Path<? extends StatusAttributeSubNetStatusRelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QStatusAttributeSubNetStatusRelation(PathMetadata metadata) {
        super(StatusAttributeSubNetStatusRelation.class, metadata);
    }

}

