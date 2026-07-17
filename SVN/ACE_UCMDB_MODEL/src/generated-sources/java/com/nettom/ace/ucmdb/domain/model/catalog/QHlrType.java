package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHlrType is a Querydsl query type for HlrType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHlrType extends EntityPathBase<HlrType> {

    private static final long serialVersionUID = -1257781780L;

    public static final QHlrType hlrType = new QHlrType("hlrType");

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

    public final NumberPath<Integer> maxNbSubscribers = createNumber("maxNbSubscribers", Integer.class);

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QHlrType(String variable) {
        super(HlrType.class, forVariable(variable));
    }

    public QHlrType(Path<? extends HlrType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHlrType(PathMetadata metadata) {
        super(HlrType.class, metadata);
    }

}

