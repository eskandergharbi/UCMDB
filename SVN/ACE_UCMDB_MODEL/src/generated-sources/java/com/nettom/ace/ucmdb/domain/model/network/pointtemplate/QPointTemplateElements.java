package com.nettom.ace.ucmdb.domain.model.network.pointtemplate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPointTemplateElements is a Querydsl query type for PointTemplateElements
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPointTemplateElements extends EntityPathBase<PointTemplateElements> {

    private static final long serialVersionUID = -973456490L;

    public static final QPointTemplateElements pointTemplateElements = new QPointTemplateElements("pointTemplateElements");

    public final StringPath elementId = createString("elementId");

    public final StringPath id = createString("id");

    public final EnumPath<PointTemplateElements.PointElementType> node = createEnum("node", PointTemplateElements.PointElementType.class);

    public final StringPath pointTemplate = createString("pointTemplate");

    public QPointTemplateElements(String variable) {
        super(PointTemplateElements.class, forVariable(variable));
    }

    public QPointTemplateElements(Path<? extends PointTemplateElements> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPointTemplateElements(PathMetadata metadata) {
        super(PointTemplateElements.class, metadata);
    }

}

