package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSplitterType is a Querydsl query type for SplitterType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSplitterType extends EntityPathBase<SplitterType> {

    private static final long serialVersionUID = -8523907L;

    public static final QSplitterType splitterType = new QSplitterType("splitterType");

    public final QNodeType _super = new QNodeType(this);

    public final EnumPath<SplitterType.ConnectorType> connectorType = createEnum("connectorType", SplitterType.ConnectorType.class);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final NumberPath<Float> depth = createNumber("depth", Float.class);

    public final BooleanPath dirCoupler = createBoolean("dirCoupler");

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final NumberPath<Float> height = createNumber("height", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> impedance = createNumber("impedance", Float.class);

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final NumberPath<Integer> nmbOfports = createNumber("nmbOfports", Integer.class);

    public final StringPath tempRange = createString("tempRange");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public final NumberPath<Float> weight = createNumber("weight", Float.class);

    public final NumberPath<Float> width = createNumber("width", Float.class);

    public QSplitterType(String variable) {
        super(SplitterType.class, forVariable(variable));
    }

    public QSplitterType(Path<? extends SplitterType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSplitterType(PathMetadata metadata) {
        super(SplitterType.class, metadata);
    }

}

