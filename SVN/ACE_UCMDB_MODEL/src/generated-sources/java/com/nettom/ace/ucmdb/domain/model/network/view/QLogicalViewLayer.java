package com.nettom.ace.ucmdb.domain.model.network.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QLogicalViewLayer is a Querydsl query type for LogicalViewLayer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalViewLayer extends EntityPathBase<LogicalViewLayer> {

    private static final long serialVersionUID = 1252349701L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QLogicalViewLayer logicalViewLayer = new QLogicalViewLayer("logicalViewLayer");

    public final BooleanPath condensed = createBoolean("condensed");

    public final BooleanPath condensedPhysical = createBoolean("condensedPhysical");

    public final StringPath id = createString("id");

    public final BooleanPath labelVisible = createBoolean("labelVisible");

    public final EnumPath<LogicalViewLayer.LayerType> layerType = createEnum("layerType", LogicalViewLayer.LayerType.class);

    public final StringPath name = createString("name");

    public final StringPath nepStatus = createString("nepStatus");

    public final QNetworkView networkView;

    public final SetPath<LogicalViewLayerStyle, QLogicalViewLayerStyle> styles = this.<LogicalViewLayerStyle, QLogicalViewLayerStyle>createSet("styles", LogicalViewLayerStyle.class, QLogicalViewLayerStyle.class, PathInits.DIRECT2);

    public final BooleanPath visible = createBoolean("visible");

    public QLogicalViewLayer(String variable) {
        this(LogicalViewLayer.class, forVariable(variable), INITS);
    }

    public QLogicalViewLayer(Path<? extends LogicalViewLayer> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QLogicalViewLayer(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QLogicalViewLayer(PathMetadata metadata, PathInits inits) {
        this(LogicalViewLayer.class, metadata, inits);
    }

    public QLogicalViewLayer(Class<? extends LogicalViewLayer> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.networkView = inits.isInitialized("networkView") ? new QNetworkView(forProperty("networkView")) : null;
    }

}

