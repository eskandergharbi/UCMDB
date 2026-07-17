package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMscType is a Querydsl query type for MscType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMscType extends EntityPathBase<MscType> {

    private static final long serialVersionUID = -928679429L;

    public static final QMscType mscType = new QMscType("mscType");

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

    public final NumberPath<Integer> max2GCells = createNumber("max2GCells", Integer.class);

    public final NumberPath<Integer> max2GCells4EachLocArea = createNumber("max2GCells4EachLocArea", Integer.class);

    public final NumberPath<Double> max2GErlangs = createNumber("max2GErlangs", Double.class);

    public final NumberPath<Double> max2GErlangs4EachLocArea = createNumber("max2GErlangs4EachLocArea", Double.class);

    public final NumberPath<Integer> max2GSubscribers = createNumber("max2GSubscribers", Integer.class);

    public final NumberPath<Integer> max2GSubscribers4EachLocArea = createNumber("max2GSubscribers4EachLocArea", Integer.class);

    public final NumberPath<Integer> max3GCells = createNumber("max3GCells", Integer.class);

    public final NumberPath<Integer> max3GCells4EachLocArea = createNumber("max3GCells4EachLocArea", Integer.class);

    public final NumberPath<Double> max3GErlangs = createNumber("max3GErlangs", Double.class);

    public final NumberPath<Double> max3GErlangs4EachLocArea = createNumber("max3GErlangs4EachLocArea", Double.class);

    public final NumberPath<Integer> max3GSubscribers = createNumber("max3GSubscribers", Integer.class);

    public final NumberPath<Integer> max3GSubscribers4EachLocArea = createNumber("max3GSubscribers4EachLocArea", Integer.class);

    public final NumberPath<Integer> maxBcchSdcch = createNumber("maxBcchSdcch", Integer.class);

    public final NumberPath<Integer> maxBcchSdcch4EachLocArea = createNumber("maxBcchSdcch4EachLocArea", Integer.class);

    public final NumberPath<Integer> maxBscs = createNumber("maxBscs", Integer.class);

    public final NumberPath<Double> maxErlangs = createNumber("maxErlangs", Double.class);

    public final NumberPath<Integer> maxPagingCap = createNumber("maxPagingCap", Integer.class);

    public final NumberPath<Integer> maxRncs = createNumber("maxRncs", Integer.class);

    public final NumberPath<Integer> maxSubscribers = createNumber("maxSubscribers", Integer.class);

    public final NumberPath<Integer> maxTrxs = createNumber("maxTrxs", Integer.class);

    public final NumberPath<Integer> maxTrxs4EachLocArea = createNumber("maxTrxs4EachLocArea", Integer.class);

    public final NumberPath<Integer> mscBhca = createNumber("mscBhca", Integer.class);

    //inherited
    public final StringPath name = _super.name;

    public final StringPath transmissionStandard = createString("transmissionStandard");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QMscType(String variable) {
        super(MscType.class, forVariable(variable));
    }

    public QMscType(Path<? extends MscType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMscType(PathMetadata metadata) {
        super(MscType.class, metadata);
    }

}

