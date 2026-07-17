package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCoreElementTypeFunctionalRole is a Querydsl query type for CoreElementTypeFunctionalRole
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoreElementTypeFunctionalRole extends EntityPathBase<CoreElementTypeFunctionalRole> {

    private static final long serialVersionUID = 1699896020L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCoreElementTypeFunctionalRole coreElementTypeFunctionalRole = new QCoreElementTypeFunctionalRole("coreElementTypeFunctionalRole");

    public final QCoreElementTypeFunctRolePK id;

    public QCoreElementTypeFunctionalRole(String variable) {
        this(CoreElementTypeFunctionalRole.class, forVariable(variable), INITS);
    }

    public QCoreElementTypeFunctionalRole(Path<? extends CoreElementTypeFunctionalRole> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCoreElementTypeFunctionalRole(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCoreElementTypeFunctionalRole(PathMetadata metadata, PathInits inits) {
        this(CoreElementTypeFunctionalRole.class, metadata, inits);
    }

    public QCoreElementTypeFunctionalRole(Class<? extends CoreElementTypeFunctionalRole> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.id = inits.isInitialized("id") ? new QCoreElementTypeFunctRolePK(forProperty("id")) : null;
    }

}

