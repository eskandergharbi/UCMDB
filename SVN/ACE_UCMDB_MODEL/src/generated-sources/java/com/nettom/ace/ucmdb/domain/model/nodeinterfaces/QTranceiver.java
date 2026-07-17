package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTranceiver is a Querydsl query type for Tranceiver
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTranceiver extends EntityPathBase<Tranceiver> {

    private static final long serialVersionUID = -931451982L;

    public static final QTranceiver tranceiver = new QTranceiver("tranceiver");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath acronym = createString("acronym");

    public final StringPath catalogId = createString("catalogId");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> channel = createNumber("channel", Integer.class);

    public final NumberPath<Float> chromaticDispersion = createNumber("chromaticDispersion", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType> connector = createEnum("connector", com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType.class);

    public final NumberPath<Float> dispersionTolerance = createNumber("dispersionTolerance", Float.class);

    public final NumberPath<Float> distance = createNumber("distance", Float.class);

    public final StringPath elementDescription = createString("elementDescription");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath internalPartNumber = createString("internalPartNumber");

    public final NumberPath<Integer> lambda = createNumber("lambda", Integer.class);

    public final NumberPath<Integer> linkBudget = createNumber("linkBudget", Integer.class);

    public final NumberPath<Float> loss = createNumber("loss", Float.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final NumberPath<Float> maxOpPwrOutput = createNumber("maxOpPwrOutput", Float.class);

    public final NumberPath<Float> maxOptRecSensibility = createNumber("maxOptRecSensibility", Float.class);

    public final NumberPath<Float> maxOutExtinction = createNumber("maxOutExtinction", Float.class);

    public final NumberPath<Float> maxPwrConsumption = createNumber("maxPwrConsumption", Float.class);

    public final NumberPath<Float> minOptPwrOutput = createNumber("minOptPwrOutput", Float.class);

    public final NumberPath<Float> minOptRecSensibility = createNumber("minOptRecSensibility", Float.class);

    public final NumberPath<Float> minOutExtinction = createNumber("minOutExtinction", Float.class);

    public final NumberPath<Float> minPwrConsumption = createNumber("minPwrConsumption", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode> mode = createEnum("mode", com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Float> osnrTolerance = createNumber("osnrTolerance", Float.class);

    public final StringPath partNumber = createString("partNumber");

    public final StringPath realType = createString("realType");

    public final StringPath softwareVersion = createString("softwareVersion");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath tranceiverCode = createString("tranceiverCode");

    public final EnumPath<PortMeduimType> transceiverMeduimType = createEnum("transceiverMeduimType", PortMeduimType.class);

    public QTranceiver(String variable) {
        super(Tranceiver.class, forVariable(variable));
    }

    public QTranceiver(Path<? extends Tranceiver> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTranceiver(PathMetadata metadata) {
        super(Tranceiver.class, metadata);
    }

}

