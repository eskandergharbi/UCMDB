package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPassiveCategory is a Querydsl query type for InvPassiveCategory
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPassiveCategory extends EntityPathBase<InvPassiveCategory> {

    private static final long serialVersionUID = 900564491L;

    public static final QInvPassiveCategory invPassiveCategory = new QInvPassiveCategory("invPassiveCategory");

    public final StringPath catalogCategory = createString("catalogCategory");

    public final StringPath catalogName = createString("catalogName");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath passiveElementStatusDefaultValue = createString("passiveElementStatusDefaultValue");

    public final StringPath peStatusName = createString("peStatusName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.catalog.CategoryType> vertexCategory = createEnum("vertexCategory", com.nettom.ace.ucmdb.domain.model.catalog.CategoryType.class);

    public QInvPassiveCategory(String variable) {
        super(InvPassiveCategory.class, forVariable(variable));
    }

    public QInvPassiveCategory(Path<? extends InvPassiveCategory> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPassiveCategory(PathMetadata metadata) {
        super(InvPassiveCategory.class, metadata);
    }

}

