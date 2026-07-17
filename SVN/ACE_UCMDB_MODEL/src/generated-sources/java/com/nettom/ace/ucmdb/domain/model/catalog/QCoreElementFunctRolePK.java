package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoreElementFunctRolePK is a Querydsl query type for CoreElementFunctRolePK
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QCoreElementFunctRolePK extends BeanPath<CoreElementFunctRolePK> {

    private static final long serialVersionUID = 190883456L;

    public static final QCoreElementFunctRolePK coreElementFunctRolePK = new QCoreElementFunctRolePK("coreElementFunctRolePK");

    public final StringPath coreElementId = createString("coreElementId");

    public final StringPath functionalRoleId = createString("functionalRoleId");

    public QCoreElementFunctRolePK(String variable) {
        super(CoreElementFunctRolePK.class, forVariable(variable));
    }

    public QCoreElementFunctRolePK(Path<? extends CoreElementFunctRolePK> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoreElementFunctRolePK(PathMetadata metadata) {
        super(CoreElementFunctRolePK.class, metadata);
    }

}

