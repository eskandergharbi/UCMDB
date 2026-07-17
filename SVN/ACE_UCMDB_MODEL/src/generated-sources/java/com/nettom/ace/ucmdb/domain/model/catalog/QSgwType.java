package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSgwType is a Querydsl query type for SgwType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSgwType extends EntityPathBase<SgwType> {

    private static final long serialVersionUID = -223704031L;

    public static final QSgwType sgwType = new QSgwType("sgwType");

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

    public final NumberPath<Double> maxNbThroughput = createNumber("maxNbThroughput", Double.class);

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QSgwType(String variable) {
        super(SgwType.class, forVariable(variable));
    }

    public QSgwType(Path<? extends SgwType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSgwType(PathMetadata metadata) {
        super(SgwType.class, metadata);
    }

}

