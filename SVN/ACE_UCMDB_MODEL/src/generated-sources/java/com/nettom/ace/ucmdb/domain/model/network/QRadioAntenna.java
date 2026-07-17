package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRadioAntenna is a Querydsl query type for RadioAntenna
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRadioAntenna extends EntityPathBase<RadioAntenna> {

    private static final long serialVersionUID = 1833682671L;

    public static final QRadioAntenna radioAntenna = new QRadioAntenna("radioAntenna");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath antennaSupport = createString("antennaSupport");

    public final NumberPath<Float> azimuth = createNumber("azimuth", Float.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementNodeId = createString("elementNodeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Float> landHeight = createNumber("landHeight", Float.class);

    public final NumberPath<Float> mechanicalDowntilt = createNumber("mechanicalDowntilt", Float.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath radioAntennaType = createString("radioAntennaType");

    public final NumberPath<Long> sector = createNumber("sector", Long.class);

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Float> surfaceHeight = createNumber("surfaceHeight", Float.class);

    public final StringPath versionId = createString("versionId");

    public final EnumPath<RadioAntenna.RadioVisibility> visibility = createEnum("visibility", RadioAntenna.RadioVisibility.class);

    public final NumberPath<Float> vswr = createNumber("vswr", Float.class);

    public QRadioAntenna(String variable) {
        super(RadioAntenna.class, forVariable(variable));
    }

    public QRadioAntenna(Path<? extends RadioAntenna> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRadioAntenna(PathMetadata metadata) {
        super(RadioAntenna.class, metadata);
    }

}

