package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeInterfaceTypeData is a Querydsl query type for NodeInterfaceTypeData
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeInterfaceTypeData extends EntityPathBase<NodeInterfaceTypeData> {

    private static final long serialVersionUID = -238268208L;

    public static final QNodeInterfaceTypeData nodeInterfaceTypeData = new QNodeInterfaceTypeData("nodeInterfaceTypeData");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final StringPath description = createString("description");

    public final EnumPath<NodeInterfaceType> oduType = createEnum("oduType", NodeInterfaceType.class);

    public final EnumPath<NodeInterfaceType> portType = createEnum("portType", NodeInterfaceType.class);

    public QNodeInterfaceTypeData(String variable) {
        super(NodeInterfaceTypeData.class, forVariable(variable));
    }

    public QNodeInterfaceTypeData(Path<? extends NodeInterfaceTypeData> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeInterfaceTypeData(PathMetadata metadata) {
        super(NodeInterfaceTypeData.class, metadata);
    }

}

