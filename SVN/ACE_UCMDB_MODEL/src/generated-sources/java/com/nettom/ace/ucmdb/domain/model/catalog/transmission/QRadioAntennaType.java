package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRadioAntennaType is a Querydsl query type for RadioAntennaType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRadioAntennaType extends EntityPathBase<RadioAntennaType> {

    private static final long serialVersionUID = 1249796880L;

    public static final QRadioAntennaType radioAntennaType = new QRadioAntennaType("radioAntennaType");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QNodeType _super = new com.nettom.ace.ucmdb.domain.model.catalog.QNodeType(this);

    public final EnumPath<RadioAntennaType.ConnectorPosition> connectorPosition = createEnum("connectorPosition", RadioAntennaType.ConnectorPosition.class);

    public final StringPath connectorType = createString("connectorType");

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    public final NumberPath<Float> depth = createNumber("depth", Float.class);

    public final EnumPath<RadioAntennaType.Directionality> directionality = createEnum("directionality", RadioAntennaType.Directionality.class);

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final NumberPath<Float> flatEqArea = createNumber("flatEqArea", Float.class);

    public final NumberPath<Float> frontBackRatio = createNumber("frontBackRatio", Float.class);

    public final NumberPath<Float> height = createNumber("height", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> impedance = createNumber("impedance", Float.class);

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final NumberPath<Float> maxElectDownTilt = createNumber("maxElectDownTilt", Float.class);

    public final NumberPath<Float> maxMecanDownTilt = createNumber("maxMecanDownTilt", Float.class);

    public final NumberPath<Float> maxOperatingTemp = createNumber("maxOperatingTemp", Float.class);

    public final NumberPath<Float> minElectDownTilt = createNumber("minElectDownTilt", Float.class);

    public final NumberPath<Float> minMecanDownTilt = createNumber("minMecanDownTilt", Float.class);

    public final NumberPath<Float> minOperatingTemp = createNumber("minOperatingTemp", Float.class);

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final EnumPath<RadioAntennaType.Polarization> polarization = createEnum("polarization", RadioAntennaType.Polarization.class);

    public final NumberPath<Integer> portNumber = createNumber("portNumber", Integer.class);

    public final NumberPath<Float> portToPortIso = createNumber("portToPortIso", Float.class);

    public final NumberPath<Float> ratedPower = createNumber("ratedPower", Float.class);

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public final NumberPath<Float> vswr = createNumber("vswr", Float.class);

    public final StringPath warehousecode = createString("warehousecode");

    public final NumberPath<Float> weight = createNumber("weight", Float.class);

    public final NumberPath<Float> width = createNumber("width", Float.class);

    public final NumberPath<Integer> windSurvRating = createNumber("windSurvRating", Integer.class);

    public final NumberPath<Integer> WLoadFrontal = createNumber("WLoadFrontal", Integer.class);

    public final NumberPath<Integer> WLoadLateral = createNumber("WLoadLateral", Integer.class);

    public QRadioAntennaType(String variable) {
        super(RadioAntennaType.class, forVariable(variable));
    }

    public QRadioAntennaType(Path<? extends RadioAntennaType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRadioAntennaType(PathMetadata metadata) {
        super(RadioAntennaType.class, metadata);
    }

}

