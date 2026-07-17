package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMduType is a Querydsl query type for MduType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMduType extends EntityPathBase<MduType> {

    private static final long serialVersionUID = -1341493316L;

    public static final QMduType mduType = new QMduType("mduType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QMduType(String variable) {
        super(MduType.class, forVariable(variable));
    }

    public QMduType(Path<? extends MduType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMduType(PathMetadata metadata) {
        super(MduType.class, metadata);
    }

}

