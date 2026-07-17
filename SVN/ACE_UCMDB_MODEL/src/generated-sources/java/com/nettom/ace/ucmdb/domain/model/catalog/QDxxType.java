package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDxxType is a Querydsl query type for DxxType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDxxType extends EntityPathBase<DxxType> {

    private static final long serialVersionUID = -163738270L;

    public static final QDxxType dxxType = new QDxxType("dxxType");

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

    public QDxxType(String variable) {
        super(DxxType.class, forVariable(variable));
    }

    public QDxxType(Path<? extends DxxType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDxxType(PathMetadata metadata) {
        super(DxxType.class, metadata);
    }

}

