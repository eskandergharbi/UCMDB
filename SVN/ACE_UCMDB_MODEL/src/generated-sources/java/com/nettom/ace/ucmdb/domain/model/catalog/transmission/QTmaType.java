package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTmaType is a Querydsl query type for TmaType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTmaType extends EntityPathBase<TmaType> {

    private static final long serialVersionUID = -620329228L;

    public static final QTmaType tmaType = new QTmaType("tmaType");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QNodeType _super = new com.nettom.ace.ucmdb.domain.model.catalog.QNodeType(this);

    public final NumberPath<Float> bypassLoss = createNumber("bypassLoss", Float.class);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final NumberPath<Float> gain = createNumber("gain", Float.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final NumberPath<Float> returnLoss = createNumber("returnLoss", Float.class);

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QTmaType(String variable) {
        super(TmaType.class, forVariable(variable));
    }

    public QTmaType(Path<? extends TmaType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTmaType(PathMetadata metadata) {
        super(TmaType.class, metadata);
    }

}

