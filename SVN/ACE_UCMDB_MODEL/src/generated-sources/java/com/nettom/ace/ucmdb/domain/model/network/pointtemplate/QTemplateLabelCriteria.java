package com.nettom.ace.ucmdb.domain.model.network.pointtemplate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTemplateLabelCriteria is a Querydsl query type for TemplateLabelCriteria
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTemplateLabelCriteria extends EntityPathBase<TemplateLabelCriteria> {

    private static final long serialVersionUID = -1205898642L;

    public static final QTemplateLabelCriteria templateLabelCriteria = new QTemplateLabelCriteria("templateLabelCriteria");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> order = createNumber("order", Integer.class);

    public final EnumPath<PointTemplateElements.PointElementType> templateElementType = createEnum("templateElementType", PointTemplateElements.PointElementType.class);

    public final StringPath templateId = createString("templateId");

    public QTemplateLabelCriteria(String variable) {
        super(TemplateLabelCriteria.class, forVariable(variable));
    }

    public QTemplateLabelCriteria(Path<? extends TemplateLabelCriteria> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTemplateLabelCriteria(PathMetadata metadata) {
        super(TemplateLabelCriteria.class, metadata);
    }

}

