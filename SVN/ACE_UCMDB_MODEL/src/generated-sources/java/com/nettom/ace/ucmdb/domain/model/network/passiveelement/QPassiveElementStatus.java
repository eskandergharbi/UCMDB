package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPassiveElementStatus is a Querydsl query type for PassiveElementStatus
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPassiveElementStatus extends EntityPathBase<PassiveElementStatus> {

    private static final long serialVersionUID = 29028345L;

    public static final QPassiveElementStatus passiveElementStatus = new QPassiveElementStatus("passiveElementStatus");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QPassiveElementStatus(String variable) {
        super(PassiveElementStatus.class, forVariable(variable));
    }

    public QPassiveElementStatus(Path<? extends PassiveElementStatus> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPassiveElementStatus(PathMetadata metadata) {
        super(PassiveElementStatus.class, metadata);
    }

}

