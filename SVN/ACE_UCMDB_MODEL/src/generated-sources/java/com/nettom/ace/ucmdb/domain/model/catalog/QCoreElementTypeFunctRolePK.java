package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoreElementTypeFunctRolePK is a Querydsl query type for CoreElementTypeFunctRolePK
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QCoreElementTypeFunctRolePK extends BeanPath<CoreElementTypeFunctRolePK> {

    private static final long serialVersionUID = 1818369894L;

    public static final QCoreElementTypeFunctRolePK coreElementTypeFunctRolePK = new QCoreElementTypeFunctRolePK("coreElementTypeFunctRolePK");

    public final StringPath coreElementTypeId = createString("coreElementTypeId");

    public final StringPath functionalRoleId = createString("functionalRoleId");

    public QCoreElementTypeFunctRolePK(String variable) {
        super(CoreElementTypeFunctRolePK.class, forVariable(variable));
    }

    public QCoreElementTypeFunctRolePK(Path<? extends CoreElementTypeFunctRolePK> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoreElementTypeFunctRolePK(PathMetadata metadata) {
        super(CoreElementTypeFunctRolePK.class, metadata);
    }

}

