package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QENodeBType is a Querydsl query type for ENodeBType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QENodeBType extends EntityPathBase<ENodeBType> {

    private static final long serialVersionUID = 1757490897L;

    public static final QENodeBType eNodeBType = new QENodeBType("eNodeBType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final NumberPath<Float> downlinkPeakThroughput = createNumber("downlinkPeakThroughput", Float.class);

    public final StringPath dType = createString("dType");

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final BooleanPath icicSupported = createBoolean("icicSupported");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Float> maxNbCells = createNumber("maxNbCells", Float.class);

    public final NumberPath<Float> maxNbOutgoingPorts = createNumber("maxNbOutgoingPorts", Float.class);

    public final NumberPath<Float> maxNbUsersSupp = createNumber("maxNbUsersSupp", Float.class);

    public final NumberPath<Float> maxPowerInDownlink = createNumber("maxPowerInDownlink", Float.class);

    //inherited
    public final StringPath name = _super.name;

    public final StringPath roleTypeContainer = createString("roleTypeContainer");

    public final BooleanPath tddSupported = createBoolean("tddSupported");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public final BooleanPath uplink64QAMSupported = createBoolean("uplink64QAMSupported");

    public final NumberPath<Float> uplinkPeakThroughput = createNumber("uplinkPeakThroughput", Float.class);

    public QENodeBType(String variable) {
        super(ENodeBType.class, forVariable(variable));
    }

    public QENodeBType(Path<? extends ENodeBType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QENodeBType(PathMetadata metadata) {
        super(ENodeBType.class, metadata);
    }

}

