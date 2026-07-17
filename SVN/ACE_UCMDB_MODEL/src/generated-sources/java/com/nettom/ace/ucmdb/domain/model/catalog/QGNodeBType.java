package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGNodeBType is a Querydsl query type for GNodeBType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGNodeBType extends EntityPathBase<GNodeBType> {

    private static final long serialVersionUID = 1364463887L;

    public static final QGNodeBType gNodeBType = new QGNodeBType("gNodeBType");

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

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QGNodeBType(String variable) {
        super(GNodeBType.class, forVariable(variable));
    }

    public QGNodeBType(Path<? extends GNodeBType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGNodeBType(PathMetadata metadata) {
        super(GNodeBType.class, metadata);
    }

}

