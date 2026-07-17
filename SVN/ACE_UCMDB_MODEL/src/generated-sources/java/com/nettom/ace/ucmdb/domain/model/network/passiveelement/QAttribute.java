package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAttribute is a Querydsl query type for Attribute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAttribute extends EntityPathBase<Attribute> {

    private static final long serialVersionUID = 1096888330L;

    public static final QAttribute attribute = new QAttribute("attribute");

    public final StringPath attributeTypeDetails = createString("attributeTypeDetails");

    public final StringPath category = createString("category");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> index = createNumber("index", Integer.class);

    public final BooleanPath mandatory = createBoolean("mandatory");

    public final StringPath name = createString("name");

    public final BooleanPath readOnly = createBoolean("readOnly");

    public final StringPath role = createString("role");

    public QAttribute(String variable) {
        super(Attribute.class, forVariable(variable));
    }

    public QAttribute(Path<? extends Attribute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAttribute(PathMetadata metadata) {
        super(Attribute.class, metadata);
    }

}

