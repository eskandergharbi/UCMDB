package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSgsnType is a Querydsl query type for SgsnType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSgsnType extends EntityPathBase<SgsnType> {

    private static final long serialVersionUID = 1563511397L;

    public static final QSgsnType sgsnType = new QSgsnType("sgsnType");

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

    public final NumberPath<Double> maxAttachedSubscribers = createNumber("maxAttachedSubscribers", Double.class);

    public final NumberPath<Double> maxNb2gCells = createNumber("maxNb2gCells", Double.class);

    public final NumberPath<Double> maxNb2gPsSubscribers = createNumber("maxNb2gPsSubscribers", Double.class);

    public final NumberPath<Double> maxNb2gThroughput = createNumber("maxNb2gThroughput", Double.class);

    public final NumberPath<Double> maxNb3gCells = createNumber("maxNb3gCells", Double.class);

    public final NumberPath<Double> maxNb3gPsSubscribers = createNumber("maxNb3gPsSubscribers", Double.class);

    public final NumberPath<Double> maxNb3gThroughput = createNumber("maxNb3gThroughput", Double.class);

    public final NumberPath<Double> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Double.class);

    public final NumberPath<Double> maxNbBcchSdcch = createNumber("maxNbBcchSdcch", Double.class);

    public final NumberPath<Double> maxNbOfBscs = createNumber("maxNbOfBscs", Double.class);

    public final NumberPath<Double> maxNbOfRncs = createNumber("maxNbOfRncs", Double.class);

    public final NumberPath<Double> maxNbTrxs = createNumber("maxNbTrxs", Double.class);

    public final NumberPath<Double> maxPagCapacity = createNumber("maxPagCapacity", Double.class);

    public final NumberPath<Double> maxThroughput = createNumber("maxThroughput", Double.class);

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QSgsnType(String variable) {
        super(SgsnType.class, forVariable(variable));
    }

    public QSgsnType(Path<? extends SgsnType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSgsnType(PathMetadata metadata) {
        super(SgsnType.class, metadata);
    }

}

