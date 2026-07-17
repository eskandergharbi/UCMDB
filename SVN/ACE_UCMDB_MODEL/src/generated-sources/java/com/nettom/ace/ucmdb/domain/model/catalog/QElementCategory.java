package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QElementCategory is a Querydsl query type for ElementCategory
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QElementCategory extends EntityPathBase<ElementCategory> {

    private static final long serialVersionUID = -652773954L;

    public static final QElementCategory elementCategory = new QElementCategory("elementCategory");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QElementCategory(String variable) {
        super(ElementCategory.class, forVariable(variable));
    }

    public QElementCategory(Path<? extends ElementCategory> path) {
        super(path.getType(), path.getMetadata());
    }

    public QElementCategory(PathMetadata metadata) {
        super(ElementCategory.class, metadata);
    }

}

