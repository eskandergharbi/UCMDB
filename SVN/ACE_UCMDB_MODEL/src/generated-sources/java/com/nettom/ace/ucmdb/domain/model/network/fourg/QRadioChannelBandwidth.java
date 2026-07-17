package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRadioChannelBandwidth is a Querydsl query type for RadioChannelBandwidth
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRadioChannelBandwidth extends EntityPathBase<RadioChannelBandwidth> {

    private static final long serialVersionUID = -1581592811L;

    public static final QRadioChannelBandwidth radioChannelBandwidth = new QRadioChannelBandwidth("radioChannelBandwidth");

    public final NumberPath<Float> channelBandwidth = createNumber("channelBandwidth", Float.class);

    public final StringPath earfcn = createString("earfcn");

    public final StringPath id = createString("id");

    public QRadioChannelBandwidth(String variable) {
        super(RadioChannelBandwidth.class, forVariable(variable));
    }

    public QRadioChannelBandwidth(Path<? extends RadioChannelBandwidth> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRadioChannelBandwidth(PathMetadata metadata) {
        super(RadioChannelBandwidth.class, metadata);
    }

}

