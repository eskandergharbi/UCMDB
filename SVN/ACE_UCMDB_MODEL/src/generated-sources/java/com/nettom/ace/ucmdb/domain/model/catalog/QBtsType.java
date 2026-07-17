package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBtsType is a Querydsl query type for BtsType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBtsType extends EntityPathBase<BtsType> {

    private static final long serialVersionUID = -2057879841L;

    public static final QBtsType btsType = new QBtsType("btsType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final StringPath dType = createString("dType");

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final NumberPath<Float> fraAbisLoadThreshold = createNumber("fraAbisLoadThreshold", Float.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Float> maxGprsDLTrput = createNumber("maxGprsDLTrput", Float.class);

    public final NumberPath<Float> maxGprsDLTrput4eachCell = createNumber("maxGprsDLTrput4eachCell", Float.class);

    public final NumberPath<Float> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Float.class);

    public final NumberPath<Double> maxNbAssignedPdch4eachCellDownlink = createNumber("maxNbAssignedPdch4eachCellDownlink", Double.class);

    public final NumberPath<Float> maxNbAssignedPdchPerCellUplink = createNumber("maxNbAssignedPdchPerCellUplink", Float.class);

    public final NumberPath<Float> maxNbAssignedPdchUplink = createNumber("maxNbAssignedPdchUplink", Float.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Float> maxNbErlangs4eachCell = createNumber("maxNbErlangs4eachCell", Float.class);

    public final NumberPath<Float> maxNbOutgoingPorts = createNumber("maxNbOutgoingPorts", Float.class);

    public final NumberPath<Float> maxNbTrx = createNumber("maxNbTrx", Float.class);

    public final NumberPath<Float> maxNbTrx4eachCell = createNumber("maxNbTrx4eachCell", Float.class);

    public final NumberPath<Float> maxULThroughput = createNumber("maxULThroughput", Float.class);

    public final NumberPath<Float> maxULThroughput4eachCell = createNumber("maxULThroughput4eachCell", Float.class);

    //inherited
    public final StringPath name = _super.name;

    public final NumberPath<Float> nbPcmChan4Bts = createNumber("nbPcmChan4Bts", Float.class);

    public final NumberPath<Float> nbPcmChanPerTrx = createNumber("nbPcmChanPerTrx", Float.class);

    public final StringPath roleTypeContainer = createString("roleTypeContainer");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QBtsType(String variable) {
        super(BtsType.class, forVariable(variable));
    }

    public QBtsType(Path<? extends BtsType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBtsType(PathMetadata metadata) {
        super(BtsType.class, metadata);
    }

}

