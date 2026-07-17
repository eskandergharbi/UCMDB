package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFunctionalRole is a Querydsl query type for FunctionalRole
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFunctionalRole extends EntityPathBase<FunctionalRole> {

    private static final long serialVersionUID = -876646667L;

    public static final QFunctionalRole functionalRole = new QFunctionalRole("functionalRole");

    public final StringPath catalog = createString("catalog");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QFunctionalRole(String variable) {
        super(FunctionalRole.class, forVariable(variable));
    }

    public QFunctionalRole(Path<? extends FunctionalRole> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFunctionalRole(PathMetadata metadata) {
        super(FunctionalRole.class, metadata);
    }

}

