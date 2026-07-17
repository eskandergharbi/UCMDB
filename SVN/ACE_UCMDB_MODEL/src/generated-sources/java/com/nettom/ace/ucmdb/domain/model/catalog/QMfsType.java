package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMfsType is a Querydsl query type for MfsType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMfsType extends EntityPathBase<MfsType> {

    private static final long serialVersionUID = -1286082056L;

    public static final QMfsType mfsType = new QMfsType("mfsType");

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

    public QMfsType(String variable) {
        super(MfsType.class, forVariable(variable));
    }

    public QMfsType(Path<? extends MfsType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMfsType(PathMetadata metadata) {
        super(MfsType.class, metadata);
    }

}

