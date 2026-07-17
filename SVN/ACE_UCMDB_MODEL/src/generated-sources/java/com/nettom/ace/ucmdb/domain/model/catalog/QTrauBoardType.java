package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrauBoardType is a Querydsl query type for TrauBoardType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrauBoardType extends EntityPathBase<TrauBoardType> {

    private static final long serialVersionUID = 741883602L;

    public static final QTrauBoardType trauBoardType = new QTrauBoardType("trauBoardType");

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

    public QTrauBoardType(String variable) {
        super(TrauBoardType.class, forVariable(variable));
    }

    public QTrauBoardType(Path<? extends TrauBoardType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrauBoardType(PathMetadata metadata) {
        super(TrauBoardType.class, metadata);
    }

}

