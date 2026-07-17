package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPassiveElementAttributeTypeValuePK is a Querydsl query type for PassiveElementAttributeTypeValuePK
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QPassiveElementAttributeTypeValuePK extends BeanPath<PassiveElementAttributeTypeValuePK> {

    private static final long serialVersionUID = -940645859L;

    public static final QPassiveElementAttributeTypeValuePK passiveElementAttributeTypeValuePK = new QPassiveElementAttributeTypeValuePK("passiveElementAttributeTypeValuePK");

    public final StringPath attribute = createString("attribute");

    public final StringPath element = createString("element");

    public QPassiveElementAttributeTypeValuePK(String variable) {
        super(PassiveElementAttributeTypeValuePK.class, forVariable(variable));
    }

    public QPassiveElementAttributeTypeValuePK(Path<? extends PassiveElementAttributeTypeValuePK> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPassiveElementAttributeTypeValuePK(PathMetadata metadata) {
        super(PassiveElementAttributeTypeValuePK.class, metadata);
    }

}

