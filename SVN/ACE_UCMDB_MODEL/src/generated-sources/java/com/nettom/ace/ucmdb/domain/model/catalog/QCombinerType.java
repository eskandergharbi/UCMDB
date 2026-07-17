package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCombinerType is a Querydsl query type for CombinerType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCombinerType extends EntityPathBase<CombinerType> {

    private static final long serialVersionUID = 567737801L;

    public static final QCombinerType combinerType = new QCombinerType("combinerType");

    public final QNodeType _super = new QNodeType(this);

    public final NumberPath<Float> bandSeperation = createNumber("bandSeperation", Float.class);

    public final EnumPath<CombinerType.ConnectorType> connectorType = createEnum("connectorType", CombinerType.ConnectorType.class);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final NumberPath<Float> depth = createNumber("depth", Float.class);

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final NumberPath<Float> height = createNumber("height", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> impedance = createNumber("impedance", Float.class);

    public final NumberPath<Float> isolation = createNumber("isolation", Float.class);

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Float> maxInputPower = createNumber("maxInputPower", Float.class);

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final NumberPath<Integer> nmbOfports = createNumber("nmbOfports", Integer.class);

    public final StringPath tempRange = createString("tempRange");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public final NumberPath<Float> weight = createNumber("weight", Float.class);

    public final NumberPath<Float> width = createNumber("width", Float.class);

    public QCombinerType(String variable) {
        super(CombinerType.class, forVariable(variable));
    }

    public QCombinerType(Path<? extends CombinerType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCombinerType(PathMetadata metadata) {
        super(CombinerType.class, metadata);
    }

}

