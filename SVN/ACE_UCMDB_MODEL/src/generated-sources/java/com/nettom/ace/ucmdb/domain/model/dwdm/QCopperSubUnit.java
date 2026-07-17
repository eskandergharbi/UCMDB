package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCopperSubUnit is a Querydsl query type for CopperSubUnit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCopperSubUnit extends EntityPathBase<CopperSubUnit> {

    private static final long serialVersionUID = 1397024032L;

    public static final QCopperSubUnit copperSubUnit = new QCopperSubUnit("copperSubUnit");

    public final StringPath cable = createString("cable");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QCopperSubUnit(String variable) {
        super(CopperSubUnit.class, forVariable(variable));
    }

    public QCopperSubUnit(Path<? extends CopperSubUnit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCopperSubUnit(PathMetadata metadata) {
        super(CopperSubUnit.class, metadata);
    }

}

