package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QPassiveElementAttributeTypeValue is a Querydsl query type for PassiveElementAttributeTypeValue
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPassiveElementAttributeTypeValue extends EntityPathBase<PassiveElementAttributeTypeValue> {

    private static final long serialVersionUID = 1219131554L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QPassiveElementAttributeTypeValue passiveElementAttributeTypeValue = new QPassiveElementAttributeTypeValue("passiveElementAttributeTypeValue");

    public final QPassiveElementAttributeTypeValuePK id;

    public final StringPath value = createString("value");

    public final StringPath vertex = createString("vertex");

    public QPassiveElementAttributeTypeValue(String variable) {
        this(PassiveElementAttributeTypeValue.class, forVariable(variable), INITS);
    }

    public QPassiveElementAttributeTypeValue(Path<? extends PassiveElementAttributeTypeValue> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QPassiveElementAttributeTypeValue(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QPassiveElementAttributeTypeValue(PathMetadata metadata, PathInits inits) {
        this(PassiveElementAttributeTypeValue.class, metadata, inits);
    }

    public QPassiveElementAttributeTypeValue(Class<? extends PassiveElementAttributeTypeValue> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.id = inits.isInitialized("id") ? new QPassiveElementAttributeTypeValuePK(forProperty("id")) : null;
    }

}

