package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeBType is a Querydsl query type for NodeBType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeBType extends EntityPathBase<NodeBType> {

    private static final long serialVersionUID = 2026099326L;

    public static final QNodeBType nodeBType = new QNodeBType("nodeBType");

    public final QNodeType _super = new QNodeType(this);

    public final NumberPath<Double> availableCesPerCellinDL = createNumber("availableCesPerCellinDL", Double.class);

    public final NumberPath<Double> availableCesPerCellinUL = createNumber("availableCesPerCellinUL", Double.class);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final StringPath dType = createString("dType");

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Double> maxAvailableChannelDownlink = createNumber("maxAvailableChannelDownlink", Double.class);

    public final NumberPath<Double> maxAvailableChannelUplink = createNumber("maxAvailableChannelUplink", Double.class);

    public final NumberPath<Long> maxCsDLTrput = createNumber("maxCsDLTrput", Long.class);

    public final NumberPath<Double> maxCsULTrput = createNumber("maxCsULTrput", Double.class);

    public final NumberPath<Float> maxDLTrput = createNumber("maxDLTrput", Float.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Double> maxNbCsUsersSupp = createNumber("maxNbCsUsersSupp", Double.class);

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Double> maxNbPsUsersSupp = createNumber("maxNbPsUsersSupp", Double.class);

    public final NumberPath<Double> maxPsULTrput = createNumber("maxPsULTrput", Double.class);

    public final NumberPath<Double> maxRtwpPerCell = createNumber("maxRtwpPerCell", Double.class);

    public final NumberPath<Double> maxTrPower = createNumber("maxTrPower", Double.class);

    public final NumberPath<Double> maxTrPowerPerCell = createNumber("maxTrPowerPerCell", Double.class);

    public final NumberPath<Float> maxULTrput = createNumber("maxULTrput", Float.class);

    //inherited
    public final StringPath name = _super.name;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.NodeBTransmissionTechnology> nodeBTransmissionTechnology = createEnum("nodeBTransmissionTechnology", com.nettom.ace.ucmdb.domain.model.UserTypes.NodeBTransmissionTechnology.class);

    public final StringPath roleTypeContainer = createString("roleTypeContainer");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QNodeBType(String variable) {
        super(NodeBType.class, forVariable(variable));
    }

    public QNodeBType(Path<? extends NodeBType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeBType(PathMetadata metadata) {
        super(NodeBType.class, metadata);
    }

}

