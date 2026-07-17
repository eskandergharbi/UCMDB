package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBscType is a Querydsl query type for BscType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBscType extends EntityPathBase<BscType> {

    private static final long serialVersionUID = -2101285328L;

    public static final QBscType bscType = new QBscType("bscType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final StringPath dType = createString("dType");

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final BooleanPath gbPsTrafficAggSupported = createBoolean("gbPsTrafficAggSupported");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Double> maxNbAbisPorts = createNumber("maxNbAbisPorts", Double.class);

    public final NumberPath<Double> maxNbAssignedPdch = createNumber("maxNbAssignedPdch", Double.class);

    public final NumberPath<Double> maxNbAterCsPorts = createNumber("maxNbAterCsPorts", Double.class);

    public final NumberPath<Double> maxNbAterPsgbPorts = createNumber("maxNbAterPsgbPorts", Double.class);

    public final NumberPath<Double> maxNbBts = createNumber("maxNbBts", Double.class);

    public final NumberPath<Double> maxNbCells = createNumber("maxNbCells", Double.class);

    public final NumberPath<Double> maxNbcsSubscribers = createNumber("maxNbcsSubscribers", Double.class);

    public final NumberPath<Double> maxNbE1 = createNumber("maxNbE1", Double.class);

    public final NumberPath<Double> maxNbErlangs = createNumber("maxNbErlangs", Double.class);

    public final NumberPath<Double> maxNbEth = createNumber("maxNbEth", Double.class);

    public final NumberPath<Double> maxNbLapbdChannels = createNumber("maxNbLapbdChannels", Double.class);

    public final NumberPath<Double> maxNbPcuCards = createNumber("maxNbPcuCards", Double.class);

    public final NumberPath<Double> maxNbPsSubscribers = createNumber("maxNbPsSubscribers", Double.class);

    public final NumberPath<Double> maxNbStm = createNumber("maxNbStm", Double.class);

    public final NumberPath<Double> maxNbTrxs = createNumber("maxNbTrxs", Double.class);

    public final NumberPath<Double> maxTrPut = createNumber("maxTrPut", Double.class);

    public final NumberPath<Double> maxUpLinkThroughPut = createNumber("maxUpLinkThroughPut", Double.class);

    //inherited
    public final StringPath name = _super.name;

    public final StringPath roleTypeContainer = createString("roleTypeContainer");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QBscType(String variable) {
        super(BscType.class, forVariable(variable));
    }

    public QBscType(Path<? extends BscType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBscType(PathMetadata metadata) {
        super(BscType.class, metadata);
    }

}

