package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRanBsNodeType is a Querydsl query type for RanBsNodeType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRanBsNodeType extends EntityPathBase<RanBsNodeType> {

    private static final long serialVersionUID = 2067117040L;

    public static final QRanBsNodeType ranBsNodeType = new QRanBsNodeType("ranBsNodeType");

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

    public QRanBsNodeType(String variable) {
        super(RanBsNodeType.class, forVariable(variable));
    }

    public QRanBsNodeType(Path<? extends RanBsNodeType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRanBsNodeType(PathMetadata metadata) {
        super(RanBsNodeType.class, metadata);
    }

}

