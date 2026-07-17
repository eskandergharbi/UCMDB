package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCoreElementFunctRole is a Querydsl query type for CoreElementFunctRole
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoreElementFunctRole extends EntityPathBase<CoreElementFunctRole> {

    private static final long serialVersionUID = -1988625979L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCoreElementFunctRole coreElementFunctRole = new QCoreElementFunctRole("coreElementFunctRole");

    public final QCoreElementFunctRolePK id;

    public QCoreElementFunctRole(String variable) {
        this(CoreElementFunctRole.class, forVariable(variable), INITS);
    }

    public QCoreElementFunctRole(Path<? extends CoreElementFunctRole> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCoreElementFunctRole(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCoreElementFunctRole(PathMetadata metadata, PathInits inits) {
        this(CoreElementFunctRole.class, metadata, inits);
    }

    public QCoreElementFunctRole(Class<? extends CoreElementFunctRole> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.id = inits.isInitialized("id") ? new QCoreElementFunctRolePK(forProperty("id")) : null;
    }

}

