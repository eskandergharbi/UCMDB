package com.nettom.ace.ucmdb.domain.model.network.pointtemplate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QPointTemplate is a Querydsl query type for PointTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPointTemplate extends EntityPathBase<PointTemplate> {

    private static final long serialVersionUID = -276757121L;

    public static final QPointTemplate pointTemplate = new QPointTemplate("pointTemplate");

    public final StringPath color = createString("color");

    public final ListPath<TemplateLabelCriteria, QTemplateLabelCriteria> criteriasList = this.<TemplateLabelCriteria, QTemplateLabelCriteria>createList("criteriasList", TemplateLabelCriteria.class, QTemplateLabelCriteria.class, PathInits.DIRECT2);

    public final StringPath id = createString("id");

    public final ArrayPath<byte[], Byte> image = createArray("image", byte[].class);

    public final BooleanPath isShape = createBoolean("isShape");

    public final StringPath labelColor = createString("labelColor");

    public final NumberPath<Byte> labelPosition = createNumber("labelPosition", Byte.class);

    public final NumberPath<Byte> labelStyle = createNumber("labelStyle", Byte.class);

    public final StringPath name = createString("name");

    public final NumberPath<Byte> offset = createNumber("offset", Byte.class);

    public final StringPath separator = createString("separator");

    public final NumberPath<Byte> size = createNumber("size", Byte.class);

    public QPointTemplate(String variable) {
        super(PointTemplate.class, forVariable(variable));
    }

    public QPointTemplate(Path<? extends PointTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPointTemplate(PathMetadata metadata) {
        super(PointTemplate.class, metadata);
    }

}

