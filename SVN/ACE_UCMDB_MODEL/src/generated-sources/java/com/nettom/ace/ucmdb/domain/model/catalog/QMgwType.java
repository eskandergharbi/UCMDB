package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMgwType is a Querydsl query type for MgwType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMgwType extends EntityPathBase<MgwType> {

    private static final long serialVersionUID = -1253758821L;

    public static final QMgwType mgwType = new QMgwType("mgwType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Double> maxNbErlangs = createNumber("maxNbErlangs", Double.class);

    public final NumberPath<Double> mgwBhca = createNumber("mgwBhca", Double.class);

    //inherited
    public final StringPath name = _super.name;

    public final NumberPath<Double> simCallsMgw = createNumber("simCallsMgw", Double.class);

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QMgwType(String variable) {
        super(MgwType.class, forVariable(variable));
    }

    public QMgwType(Path<? extends MgwType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMgwType(PathMetadata metadata) {
        super(MgwType.class, metadata);
    }

}

