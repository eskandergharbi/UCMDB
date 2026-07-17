package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHssType is a Querydsl query type for HssType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHssType extends EntityPathBase<HssType> {

    private static final long serialVersionUID = -1056454202L;

    public static final QHssType hssType = new QHssType("hssType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath hssModel = createString("hssModel");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Integer> maxNbSubscribers = createNumber("maxNbSubscribers", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath transmissionStandard = createString("transmissionStandard");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QHssType(String variable) {
        super(HssType.class, forVariable(variable));
    }

    public QHssType(Path<? extends HssType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHssType(PathMetadata metadata) {
        super(HssType.class, metadata);
    }

}

