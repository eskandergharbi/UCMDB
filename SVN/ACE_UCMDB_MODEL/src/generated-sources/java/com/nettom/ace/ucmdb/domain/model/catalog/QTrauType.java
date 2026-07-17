package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrauType is a Querydsl query type for TrauType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrauType extends EntityPathBase<TrauType> {

    private static final long serialVersionUID = -324899736L;

    public static final QTrauType trauType = new QTrauType("trauType");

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

    public QTrauType(String variable) {
        super(TrauType.class, forVariable(variable));
    }

    public QTrauType(Path<? extends TrauType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrauType(PathMetadata metadata) {
        super(TrauType.class, metadata);
    }

}

