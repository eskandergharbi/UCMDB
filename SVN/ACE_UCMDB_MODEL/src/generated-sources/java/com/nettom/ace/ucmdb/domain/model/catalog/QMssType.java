package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMssType is a Querydsl query type for MssType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMssType extends EntityPathBase<MssType> {

    private static final long serialVersionUID = -913903093L;

    public static final QMssType mssType = new QMssType("mssType");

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

    public final NumberPath<Integer> max2GCells4EachLocarea = createNumber("max2GCells4EachLocarea", Integer.class);

    public final NumberPath<Double> max2GErlangs = createNumber("max2GErlangs", Double.class);

    public final NumberPath<Double> max2GErlangs4EachLocarea = createNumber("max2GErlangs4EachLocarea", Double.class);

    public final NumberPath<Integer> max2GSubscribers = createNumber("max2GSubscribers", Integer.class);

    public final NumberPath<Integer> max2GSubscribers4EachLocarea = createNumber("max2GSubscribers4EachLocarea", Integer.class);

    public final NumberPath<Integer> max3GCells = createNumber("max3GCells", Integer.class);

    public final NumberPath<Integer> max3GCells4EachLocarea = createNumber("max3GCells4EachLocarea", Integer.class);

    public final NumberPath<Double> max3GErlangs = createNumber("max3GErlangs", Double.class);

    public final NumberPath<Double> max3GErlangs4EachLocarea = createNumber("max3GErlangs4EachLocarea", Double.class);

    public final NumberPath<Integer> max3GSubscribers = createNumber("max3GSubscribers", Integer.class);

    public final NumberPath<Integer> max3GSubscribers4EachLocarea = createNumber("max3GSubscribers4EachLocarea", Integer.class);

    public final NumberPath<Integer> maxBcChSDcCh = createNumber("maxBcChSDcCh", Integer.class);

    public final NumberPath<Integer> maxBcChsDcch4EachLocarea = createNumber("maxBcChsDcch4EachLocarea", Integer.class);

    public final NumberPath<Integer> maxBscs = createNumber("maxBscs", Integer.class);

    public final NumberPath<Integer> maxE1PerBoard = createNumber("maxE1PerBoard", Integer.class);

    public final NumberPath<Float> maxErlangs = createNumber("maxErlangs", Float.class);

    public final NumberPath<Integer> maxInterfaceCards = createNumber("maxInterfaceCards", Integer.class);

    public final NumberPath<Integer> maxLinksInterfaceBoard = createNumber("maxLinksInterfaceBoard", Integer.class);

    public final NumberPath<Integer> maxLinksSignalingBoard = createNumber("maxLinksSignalingBoard", Integer.class);

    public final NumberPath<Integer> maxPagingCap = createNumber("maxPagingCap", Integer.class);

    public final NumberPath<Integer> maxRncs = createNumber("maxRncs", Integer.class);

    public final NumberPath<Integer> maxSignalingCards = createNumber("maxSignalingCards", Integer.class);

    public final NumberPath<Integer> maxSignalLinksPerBoard = createNumber("maxSignalLinksPerBoard", Integer.class);

    public final NumberPath<Integer> maxStmPerBoard = createNumber("maxStmPerBoard", Integer.class);

    public final NumberPath<Integer> maxSubscribers = createNumber("maxSubscribers", Integer.class);

    public final NumberPath<Integer> maxTrxs = createNumber("maxTrxs", Integer.class);

    public final NumberPath<Integer> maxTrxs4EachLocarea = createNumber("maxTrxs4EachLocarea", Integer.class);

    public final NumberPath<Integer> mssBhCa = createNumber("mssBhCa", Integer.class);

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QMssType(String variable) {
        super(MssType.class, forVariable(variable));
    }

    public QMssType(Path<? extends MssType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMssType(PathMetadata metadata) {
        super(MssType.class, metadata);
    }

}

