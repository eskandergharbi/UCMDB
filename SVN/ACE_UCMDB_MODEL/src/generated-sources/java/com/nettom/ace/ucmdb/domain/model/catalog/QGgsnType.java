package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGgsnType is a Querydsl query type for GgsnType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGgsnType extends EntityPathBase<GgsnType> {

    private static final long serialVersionUID = 2124623857L;

    public static final QGgsnType ggsnType = new QGgsnType("ggsnType");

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

    public final NumberPath<Integer> maxNbThroughput = createNumber("maxNbThroughput", Integer.class);

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QGgsnType(String variable) {
        super(GgsnType.class, forVariable(variable));
    }

    public QGgsnType(Path<? extends GgsnType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGgsnType(PathMetadata metadata) {
        super(GgsnType.class, metadata);
    }

}

