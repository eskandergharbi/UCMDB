package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRadioFreqChannelNum is a Querydsl query type for RadioFreqChannelNum
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRadioFreqChannelNum extends EntityPathBase<RadioFreqChannelNum> {

    private static final long serialVersionUID = -513369553L;

    public static final QRadioFreqChannelNum radioFreqChannelNum = new QRadioFreqChannelNum("radioFreqChannelNum");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology> bandTechnology = createEnum("bandTechnology", com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology.class);

    public final StringPath duplexMode = createString("duplexMode");

    public final StringPath eutraOperatingBand = createString("eutraOperatingBand");

    public final NumberPath<Long> frequencyBand = createNumber("frequencyBand", Long.class);

    public final EnumPath<RadioFreqChannelNum.RadioBandGroup> group = createEnum("group", RadioFreqChannelNum.RadioBandGroup.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> maxDownLink = createNumber("maxDownLink", Float.class);

    public final NumberPath<Long> maxDownlinkEarfcn = createNumber("maxDownlinkEarfcn", Long.class);

    public final NumberPath<Float> maxUpLink = createNumber("maxUpLink", Float.class);

    public final NumberPath<Long> maxUplinkEarfcn = createNumber("maxUplinkEarfcn", Long.class);

    public final NumberPath<Float> minDownlink = createNumber("minDownlink", Float.class);

    public final NumberPath<Long> minDownlinkEarfcn = createNumber("minDownlinkEarfcn", Long.class);

    public final NumberPath<Float> minUpLink = createNumber("minUpLink", Float.class);

    public final NumberPath<Long> minUplinkEarfcn = createNumber("minUplinkEarfcn", Long.class);

    public final StringPath name = createString("name");

    public QRadioFreqChannelNum(String variable) {
        super(RadioFreqChannelNum.class, forVariable(variable));
    }

    public QRadioFreqChannelNum(Path<? extends RadioFreqChannelNum> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRadioFreqChannelNum(PathMetadata metadata) {
        super(RadioFreqChannelNum.class, metadata);
    }

}

