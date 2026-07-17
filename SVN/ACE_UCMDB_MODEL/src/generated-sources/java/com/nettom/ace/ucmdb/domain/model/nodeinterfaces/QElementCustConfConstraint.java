package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QElementCustConfConstraint is a Querydsl query type for ElementCustConfConstraint
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QElementCustConfConstraint extends EntityPathBase<ElementCustConfConstraint> {

    private static final long serialVersionUID = 1220663109L;

    public static final QElementCustConfConstraint elementCustConfConstraint = new QElementCustConfConstraint("elementCustConfConstraint");

    public final StringPath customizedAttribute = createString("customizedAttribute");

    public final EnumPath<ElementCustConfConstraint.CustomizedProperyElement> customizedProperyElement = createEnum("customizedProperyElement", ElementCustConfConstraint.CustomizedProperyElement.class);

    public final StringPath id = createString("id");

    public final StringPath label = createString("label");

    public final StringPath value = createString("value");

    public QElementCustConfConstraint(String variable) {
        super(ElementCustConfConstraint.class, forVariable(variable));
    }

    public QElementCustConfConstraint(Path<? extends ElementCustConfConstraint> path) {
        super(path.getType(), path.getMetadata());
    }

    public QElementCustConfConstraint(PathMetadata metadata) {
        super(ElementCustConfConstraint.class, metadata);
    }

}

