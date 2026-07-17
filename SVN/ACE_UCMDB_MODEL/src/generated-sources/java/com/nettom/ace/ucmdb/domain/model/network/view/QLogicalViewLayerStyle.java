package com.nettom.ace.ucmdb.domain.model.network.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QLogicalViewLayerStyle is a Querydsl query type for LogicalViewLayerStyle
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalViewLayerStyle extends EntityPathBase<LogicalViewLayerStyle> {

    private static final long serialVersionUID = 392786348L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QLogicalViewLayerStyle logicalViewLayerStyle = new QLogicalViewLayerStyle("logicalViewLayerStyle");

    public final NumberPath<Integer> color = createNumber("color", Integer.class);

    public final BooleanPath dashed = createBoolean("dashed");

    public final StringPath id = createString("id");

    public final QLogicalViewLayer layer;

    public final StringPath name = createString("name");

    public final NumberPath<Float> strokeWidth = createNumber("strokeWidth", Float.class);

    public final BooleanPath visible = createBoolean("visible");

    public QLogicalViewLayerStyle(String variable) {
        this(LogicalViewLayerStyle.class, forVariable(variable), INITS);
    }

    public QLogicalViewLayerStyle(Path<? extends LogicalViewLayerStyle> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QLogicalViewLayerStyle(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QLogicalViewLayerStyle(PathMetadata metadata, PathInits inits) {
        this(LogicalViewLayerStyle.class, metadata, inits);
    }

    public QLogicalViewLayerStyle(Class<? extends LogicalViewLayerStyle> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.layer = inits.isInitialized("layer") ? new QLogicalViewLayer(forProperty("layer"), inits.get("layer")) : null;
    }

}

