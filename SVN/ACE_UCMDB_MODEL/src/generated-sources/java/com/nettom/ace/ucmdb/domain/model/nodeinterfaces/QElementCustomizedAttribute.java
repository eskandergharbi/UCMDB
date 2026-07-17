package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QElementCustomizedAttribute is a Querydsl query type for ElementCustomizedAttribute
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QElementCustomizedAttribute extends EntityPathBase<ElementCustomizedAttribute> {

    private static final long serialVersionUID = 239386442L;

    public static final QElementCustomizedAttribute elementCustomizedAttribute = new QElementCustomizedAttribute("elementCustomizedAttribute");

    public final BooleanPath assetConsiderable = createBoolean("assetConsiderable");

    public final BooleanPath autoImported = createBoolean("autoImported");

    public final StringPath defaultCategory = createString("defaultCategory");

    public final BooleanPath defaultImportedAndExported = createBoolean("defaultImportedAndExported");

    public final StringPath defaultValue = createString("defaultValue");

    public final StringPath documentExtensions = createString("documentExtensions");

    public final BooleanPath editable = createBoolean("editable");

    public final BooleanPath editableValue = createBoolean("editableValue");

    public final BooleanPath historyConsiderable = createBoolean("historyConsiderable");

    public final StringPath id = createString("id");

    public final BooleanPath mandatory = createBoolean("mandatory");

    public final StringPath name = createString("name");

    public final StringPath role = createString("role");

    public final EnumPath<ElementCustomizedAttribute.ElementCustomizedAttributeType> type = createEnum("type", ElementCustomizedAttribute.ElementCustomizedAttributeType.class);

    public QElementCustomizedAttribute(String variable) {
        super(ElementCustomizedAttribute.class, forVariable(variable));
    }

    public QElementCustomizedAttribute(Path<? extends ElementCustomizedAttribute> path) {
        super(path.getType(), path.getMetadata());
    }

    public QElementCustomizedAttribute(PathMetadata metadata) {
        super(ElementCustomizedAttribute.class, metadata);
    }

}

