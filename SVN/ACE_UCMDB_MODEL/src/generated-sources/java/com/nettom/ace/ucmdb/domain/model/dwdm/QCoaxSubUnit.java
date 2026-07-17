package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoaxSubUnit is a Querydsl query type for CoaxSubUnit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoaxSubUnit extends EntityPathBase<CoaxSubUnit> {

    private static final long serialVersionUID = -1546741098L;

    public static final QCoaxSubUnit coaxSubUnit = new QCoaxSubUnit("coaxSubUnit");

    public final StringPath cable = createString("cable");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QCoaxSubUnit(String variable) {
        super(CoaxSubUnit.class, forVariable(variable));
    }

    public QCoaxSubUnit(Path<? extends CoaxSubUnit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoaxSubUnit(PathMetadata metadata) {
        super(CoaxSubUnit.class, metadata);
    }

}

