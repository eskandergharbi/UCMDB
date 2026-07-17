package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMmeType is a Querydsl query type for MmeType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMmeType extends EntityPathBase<MmeType> {

    private static final long serialVersionUID = -1098607293L;

    public static final QMmeType mmeType = new QMmeType("mmeType");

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

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Long> maxNbeNodeBs = createNumber("maxNbeNodeBs", Long.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    //inherited
    public final StringPath name = _super.name;

    public final StringPath transmissionStandard = createString("transmissionStandard");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QMmeType(String variable) {
        super(MmeType.class, forVariable(variable));
    }

    public QMmeType(Path<? extends MmeType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMmeType(PathMetadata metadata) {
        super(MmeType.class, metadata);
    }

}

