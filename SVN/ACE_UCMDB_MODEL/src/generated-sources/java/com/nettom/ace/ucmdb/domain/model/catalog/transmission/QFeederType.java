package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFeederType is a Querydsl query type for FeederType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFeederType extends EntityPathBase<FeederType> {

    private static final long serialVersionUID = 172540115L;

    public static final QFeederType feederType = new QFeederType("feederType");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QNodeType _super = new com.nettom.ace.ucmdb.domain.model.catalog.QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final NumberPath<Float> diameter = createNumber("diameter", Float.class);

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QFeederType(String variable) {
        super(FeederType.class, forVariable(variable));
    }

    public QFeederType(Path<? extends FeederType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFeederType(PathMetadata metadata) {
        super(FeederType.class, metadata);
    }

}

