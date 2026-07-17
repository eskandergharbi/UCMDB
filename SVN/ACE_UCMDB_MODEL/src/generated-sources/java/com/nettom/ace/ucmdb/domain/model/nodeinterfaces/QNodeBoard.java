package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeBoard is a Querydsl query type for NodeBoard
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeBoard extends EntityPathBase<NodeBoard> {

    private static final long serialVersionUID = 1310639577L;

    public static final QNodeBoard nodeBoard = new QNodeBoard("nodeBoard");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath additionalInformation = createString("additionalInformation");

    public final NumberPath<Float> amplifierGain = createNumber("amplifierGain", Float.class);

    public final NumberPath<Float> attenuation = createNumber("attenuation", Float.class);

    public final NumberPath<Float> bandwidth = createNumber("bandwidth", Float.class);

    public final NumberPath<Integer> boardIndexOnSlot = createNumber("boardIndexOnSlot", Integer.class);

    public final StringPath boardSerialNumber = createString("boardSerialNumber");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath caption = createString("caption");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Float> chromaticDispersionSlope = createNumber("chromaticDispersionSlope", Float.class);

    public final StringPath description = createString("description");

    public final StringPath dimensionsAndWeight = createString("dimensionsAndWeight");

    public final StringPath dumpsSerialNumber = createString("dumpsSerialNumber");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath farEndId = createString("farEndId");

    public final StringPath id = createString("id");

    public final StringPath informationSource = createString("informationSource");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interfaceType = createString("interfaceType");

    public final BooleanPath isOdukProtection = createBoolean("isOdukProtection");

    public final NumberPath<Integer> issueNumber = createNumber("issueNumber", Integer.class);

    public final BooleanPath isTransponderProtection = createBoolean("isTransponderProtection");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final DateTimePath<java.time.LocalDateTime> manufacturingDate = createDateTime("manufacturingDate", java.time.LocalDateTime.class);

    public final NumberPath<Float> maximumCapacity = createNumber("maximumCapacity", Float.class);

    public final NumberPath<Float> maxRxSensitivity = createNumber("maxRxSensitivity", Float.class);

    public final StringPath mergedBoardId = createString("mergedBoardId");

    public final NumberPath<Float> minRxSensitivity = createNumber("minRxSensitivity", Float.class);

    public final StringPath model = createString("model");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Float> noseFigure = createNumber("noseFigure", Float.class);

    public final NumberPath<Float> osnrTolerance = createNumber("osnrTolerance", Float.class);

    public final NumberPath<Float> outputPower = createNumber("outputPower", Float.class);

    public final StringPath partNumber = createString("partNumber");

    public final NumberPath<Float> powerConsumption = createNumber("powerConsumption", Float.class);

    public final BooleanPath protection = createBoolean("protection");

    public final StringPath protectionBoardId = createString("protectionBoardId");

    public final StringPath protectionTo = createString("protectionTo");

    public final StringPath ranInterfaceTransmissionTechnology = createString("ranInterfaceTransmissionTechnology");

    public final NumberPath<Float> receiverSensitivity = createNumber("receiverSensitivity", Float.class);

    public final StringPath relatedNodeBoard = createString("relatedNodeBoard");

    public final StringPath slotId = createString("slotId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final BooleanPath supportPmp = createBoolean("supportPmp");

    public final StringPath terminalId = createString("terminalId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection> transmissionDirection = createEnum("transmissionDirection", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection.class);

    public final StringPath usedTechnology = createString("usedTechnology");

    public final StringPath version = createString("version");

    public final NumberPath<Float> waveLength = createNumber("waveLength", Float.class);

    public final BooleanPath xpicBoard = createBoolean("xpicBoard");

    public final StringPath xpicBoardId = createString("xpicBoardId");

    public final BooleanPath xpicSupport = createBoolean("xpicSupport");

    public final NumberPath<Float> zeroDispersionSlope = createNumber("zeroDispersionSlope", Float.class);

    public QNodeBoard(String variable) {
        super(NodeBoard.class, forVariable(variable));
    }

    public QNodeBoard(Path<? extends NodeBoard> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeBoard(PathMetadata metadata) {
        super(NodeBoard.class, metadata);
    }

}

