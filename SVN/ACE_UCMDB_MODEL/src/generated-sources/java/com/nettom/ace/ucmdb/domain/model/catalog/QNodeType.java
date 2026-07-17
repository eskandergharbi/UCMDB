package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeType is a Querydsl query type for NodeType
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QNodeType extends EntityPathBase<NodeType> {

    private static final long serialVersionUID = -488259784L;

    public static final QNodeType nodeType = new QNodeType("nodeType");

    public final StringPath defaultBoardType = createString("defaultBoardType");

    public final StringPath eqModelfamily = createString("eqModelfamily");

    public final StringPath id = createString("id");

    public final StringPath manufacturerId = createString("manufacturerId");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath typeModel = createString("typeModel");

    public QNodeType(String variable) {
        super(NodeType.class, forVariable(variable));
    }

    public QNodeType(Path<? extends NodeType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeType(PathMetadata metadata) {
        super(NodeType.class, metadata);
    }

}

