package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRadioAntennaTypeBand is a Querydsl query type for RadioAntennaTypeBand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRadioAntennaTypeBand extends EntityPathBase<RadioAntennaTypeBand> {

    private static final long serialVersionUID = -1602940013L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRadioAntennaTypeBand radioAntennaTypeBand = new QRadioAntennaTypeBand("radioAntennaTypeBand");

    public final EnumPath<RadioAntennaTypeBand.BandTechnology> bandTechnology = createEnum("bandTechnology", RadioAntennaTypeBand.BandTechnology.class);

    public final NumberPath<Float> firstSideLobe = createNumber("firstSideLobe", Float.class);

    public final NumberPath<Float> gain = createNumber("gain", Float.class);

    public final NumberPath<Float> HBeamWidth = createNumber("HBeamWidth", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> maxFrequencyRange = createNumber("maxFrequencyRange", Float.class);

    public final NumberPath<Float> minFrequencyRange = createNumber("minFrequencyRange", Float.class);

    public final com.nettom.ace.ucmdb.domain.model.network.QRadioFreqChannelNum radioFreqChannelNum;

    public final BooleanPath supportElecTilt = createBoolean("supportElecTilt");

    public final NumberPath<Float> VBeamWidth = createNumber("VBeamWidth", Float.class);

    public QRadioAntennaTypeBand(String variable) {
        this(RadioAntennaTypeBand.class, forVariable(variable), INITS);
    }

    public QRadioAntennaTypeBand(Path<? extends RadioAntennaTypeBand> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRadioAntennaTypeBand(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRadioAntennaTypeBand(PathMetadata metadata, PathInits inits) {
        this(RadioAntennaTypeBand.class, metadata, inits);
    }

    public QRadioAntennaTypeBand(Class<? extends RadioAntennaTypeBand> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.radioFreqChannelNum = inits.isInitialized("radioFreqChannelNum") ? new com.nettom.ace.ucmdb.domain.model.network.QRadioFreqChannelNum(forProperty("radioFreqChannelNum")) : null;
    }

}

