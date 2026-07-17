package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMaskType is a Querydsl query type for MaskType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMaskType extends EntityPathBase<MaskType> {

    private static final long serialVersionUID = 1405222900L;

    public static final QMaskType maskType = new QMaskType("maskType");

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DemarcationPointType> installationType = createEnum("installationType", com.nettom.ace.ucmdb.domain.model.UserTypes.DemarcationPointType.class);

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.catalog.transmission.enums.ShapeType> shapeType = createEnum("shapeType", com.nettom.ace.ucmdb.domain.model.catalog.transmission.enums.ShapeType.class);

    public QMaskType(String variable) {
        super(MaskType.class, forVariable(variable));
    }

    public QMaskType(Path<? extends MaskType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMaskType(PathMetadata metadata) {
        super(MaskType.class, metadata);
    }

}

