package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPcuCard is a Querydsl query type for PcuCard
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPcuCard extends EntityPathBase<PcuCard> {

    private static final long serialVersionUID = 1306084702L;

    public static final QPcuCard pcuCard = new QPcuCard("pcuCard");

    public final NumberPath<Float> allocatedBandwith = createNumber("allocatedBandwith", Float.class);

    public final StringPath bsc = createString("bsc");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Float> gprsDlTrput100 = createNumber("gprsDlTrput100", Float.class);

    public final NumberPath<Float> gprsDlTrput95 = createNumber("gprsDlTrput95", Float.class);

    public final NumberPath<Float> gprsDlTrput98 = createNumber("gprsDlTrput98", Float.class);

    public final StringPath id = createString("id");

    public final StringPath mfs = createString("mfs");

    public final StringPath name = createString("name");

    public final StringPath nameWithinParent = createString("nameWithinParent");

    public final NumberPath<Long> nbSimActiveGprsUsers100 = createNumber("nbSimActiveGprsUsers100", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers95 = createNumber("nbSimActiveGprsUsers95", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers98 = createNumber("nbSimActiveGprsUsers98", Long.class);

    public final NumberPath<Long> nbSimActivePdch100 = createNumber("nbSimActivePdch100", Long.class);

    public final NumberPath<Long> nbSimActivePdch95 = createNumber("nbSimActivePdch95", Long.class);

    public final NumberPath<Long> nbSimActivePdch98 = createNumber("nbSimActivePdch98", Long.class);

    public final NumberPath<Long> nbSimGprsChannels100 = createNumber("nbSimGprsChannels100", Long.class);

    public final NumberPath<Long> nbSimGprsChannels95 = createNumber("nbSimGprsChannels95", Long.class);

    public final NumberPath<Long> nbSimGprsChannels98 = createNumber("nbSimGprsChannels98", Long.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath sgsn = createString("sgsn");

    public final StringPath type = createString("type");

    public QPcuCard(String variable) {
        super(PcuCard.class, forVariable(variable));
    }

    public QPcuCard(Path<? extends PcuCard> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPcuCard(PathMetadata metadata) {
        super(PcuCard.class, metadata);
    }

}

