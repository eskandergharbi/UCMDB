package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAttribute is a Querydsl query type for InvAttribute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAttribute extends EntityPathBase<InvAttribute> {

    private static final long serialVersionUID = -782089246L;

    public static final QInvAttribute invAttribute = new QInvAttribute("invAttribute");

    public final StringPath attributeTypeDetails = createString("attributeTypeDetails");

    public final StringPath category = createString("category");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> index = createNumber("index", Integer.class);

    public final BooleanPath mandatory = createBoolean("mandatory");

    public final StringPath name = createString("name");

    public final BooleanPath readOnly = createBoolean("readOnly");

    public final StringPath role = createString("role");

    public final StringPath roleName = createString("roleName");

    public QInvAttribute(String variable) {
        super(InvAttribute.class, forVariable(variable));
    }

    public QInvAttribute(Path<? extends InvAttribute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAttribute(PathMetadata metadata) {
        super(InvAttribute.class, metadata);
    }

}

