package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTmbType is a Querydsl query type for TmbType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTmbType extends EntityPathBase<TmbType> {

    private static final long serialVersionUID = -619405707L;

    public static final QTmbType tmbType = new QTmbType("tmbType");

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

    public QTmbType(String variable) {
        super(TmbType.class, forVariable(variable));
    }

    public QTmbType(Path<? extends TmbType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTmbType(PathMetadata metadata) {
        super(TmbType.class, metadata);
    }

}

