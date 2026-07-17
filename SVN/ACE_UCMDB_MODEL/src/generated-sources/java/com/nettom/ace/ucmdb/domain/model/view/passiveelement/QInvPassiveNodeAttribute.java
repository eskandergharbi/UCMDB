package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPassiveNodeAttribute is a Querydsl query type for InvPassiveNodeAttribute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPassiveNodeAttribute extends EntityPathBase<InvPassiveNodeAttribute> {

    private static final long serialVersionUID = -793340467L;

    public static final QInvPassiveNodeAttribute invPassiveNodeAttribute = new QInvPassiveNodeAttribute("invPassiveNodeAttribute");

    public final StringPath attribute = createString("attribute");

    public final StringPath attributeName = createString("attributeName");

    public final StringPath attributeTypeDetails = createString("attributeTypeDetails");

    public final StringPath id = createString("id");

    public final StringPath value = createString("value");

    public final StringPath vertex = createString("vertex");

    public QInvPassiveNodeAttribute(String variable) {
        super(InvPassiveNodeAttribute.class, forVariable(variable));
    }

    public QInvPassiveNodeAttribute(Path<? extends InvPassiveNodeAttribute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPassiveNodeAttribute(PathMetadata metadata) {
        super(InvPassiveNodeAttribute.class, metadata);
    }

}

