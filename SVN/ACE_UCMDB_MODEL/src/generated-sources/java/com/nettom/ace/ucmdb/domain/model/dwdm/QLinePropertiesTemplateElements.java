package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QLinePropertiesTemplateElements is a Querydsl query type for LinePropertiesTemplateElements
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLinePropertiesTemplateElements extends EntityPathBase<LinePropertiesTemplateElements> {

    private static final long serialVersionUID = -619687421L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QLinePropertiesTemplateElements linePropertiesTemplateElements = new QLinePropertiesTemplateElements("linePropertiesTemplateElements");

    public final StringPath elementId = createString("elementId");

    public final EnumPath<LinePropertiesTemplateElements.ElementType> elementType = createEnum("elementType", LinePropertiesTemplateElements.ElementType.class);

    public final StringPath id = createString("id");

    public final QLinePropertiesTemplate linePropertiesTemplate;

    public QLinePropertiesTemplateElements(String variable) {
        this(LinePropertiesTemplateElements.class, forVariable(variable), INITS);
    }

    public QLinePropertiesTemplateElements(Path<? extends LinePropertiesTemplateElements> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QLinePropertiesTemplateElements(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QLinePropertiesTemplateElements(PathMetadata metadata, PathInits inits) {
        this(LinePropertiesTemplateElements.class, metadata, inits);
    }

    public QLinePropertiesTemplateElements(Class<? extends LinePropertiesTemplateElements> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.linePropertiesTemplate = inits.isInitialized("linePropertiesTemplate") ? new QLinePropertiesTemplate(forProperty("linePropertiesTemplate")) : null;
    }

}

