package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepStatusAttribute is a Querydsl query type for NepStatusAttribute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepStatusAttribute extends EntityPathBase<NepStatusAttribute> {

    private static final long serialVersionUID = -1707219240L;

    public static final QNepStatusAttribute nepStatusAttribute = new QNepStatusAttribute("nepStatusAttribute");

    public final BooleanPath defaultAutoImporter = createBoolean("defaultAutoImporter");

    public final BooleanPath defaultManual = createBoolean("defaultManual");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType> elementType = createEnum("elementType", com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType.class);

    public final BooleanPath hasDate = createBoolean("hasDate");

    public final StringPath id = createString("id");

    public final BooleanPath isActive = createBoolean("isActive");

    public final BooleanPath isFinal = createBoolean("isFinal");

    public final BooleanPath isMandatory = createBoolean("isMandatory");

    public final StringPath nepStatus = createString("nepStatus");

    public QNepStatusAttribute(String variable) {
        super(NepStatusAttribute.class, forVariable(variable));
    }

    public QNepStatusAttribute(Path<? extends NepStatusAttribute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepStatusAttribute(PathMetadata metadata) {
        super(NepStatusAttribute.class, metadata);
    }

}

