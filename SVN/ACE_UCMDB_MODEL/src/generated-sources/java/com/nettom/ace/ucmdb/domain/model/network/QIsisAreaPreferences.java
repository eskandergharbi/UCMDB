package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIsisAreaPreferences is a Querydsl query type for IsisAreaPreferences
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIsisAreaPreferences extends EntityPathBase<IsisAreaPreferences> {

    private static final long serialVersionUID = 1783138032L;

    public static final QIsisAreaPreferences isisAreaPreferences = new QIsisAreaPreferences("isisAreaPreferences");

    public final StringPath areaId = createString("areaId");

    public final StringPath equipmentModel = createString("equipmentModel");

    public final StringPath id = createString("id");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath selId = createString("selId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType> templateType = createEnum("templateType", com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType.class);

    public QIsisAreaPreferences(String variable) {
        super(IsisAreaPreferences.class, forVariable(variable));
    }

    public QIsisAreaPreferences(Path<? extends IsisAreaPreferences> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIsisAreaPreferences(PathMetadata metadata) {
        super(IsisAreaPreferences.class, metadata);
    }

}

