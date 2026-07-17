package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCategory is a Querydsl query type for Category
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCategory extends EntityPathBase<Category> {

    private static final long serialVersionUID = -745811504L;

    public static final QCategory category = new QCategory("category");

    public final StringPath catalogCategory = createString("catalogCategory");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath passiveElementStatusDefaultValue = createString("passiveElementStatusDefaultValue");

    public final BooleanPath removable = createBoolean("removable");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.catalog.CategoryType> type = createEnum("type", com.nettom.ace.ucmdb.domain.model.catalog.CategoryType.class);

    public QCategory(String variable) {
        super(Category.class, forVariable(variable));
    }

    public QCategory(Path<? extends Category> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCategory(PathMetadata metadata) {
        super(Category.class, metadata);
    }

}

