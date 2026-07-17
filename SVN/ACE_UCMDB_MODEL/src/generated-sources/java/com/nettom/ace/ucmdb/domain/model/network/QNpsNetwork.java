package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNpsNetwork is a Querydsl query type for NpsNetwork
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNpsNetwork extends EntityPathBase<NpsNetwork> {

    private static final long serialVersionUID = -995543900L;

    public static final QNpsNetwork npsNetwork = new QNpsNetwork("npsNetwork");

    public final StringPath accessmode = createString("accessmode");

    public final NumberPath<Long> acknowledgementDelay = createNumber("acknowledgementDelay", Long.class);

    public final StringPath bsused = createString("bsused");

    public final StringPath codingScheme = createString("codingScheme");

    public final StringPath comment1 = createString("comment1");

    public final StringPath dataset = createString("dataset");

    public final StringPath equipnetidx = createString("equipnetidx");

    public final BooleanPath forcePreemptionFor2G = createBoolean("forcePreemptionFor2G");

    public final BooleanPath forcePreemptionFor3G = createBoolean("forcePreemptionFor3G");

    public final StringPath gsmFrequencyBand = createString("gsmFrequencyBand");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath netadmin = createString("netadmin");

    public final StringPath owner = createString("owner");

    public final StringPath rootId = createString("rootId");

    public final NumberPath<Float> simulationTime = createNumber("simulationTime", Float.class);

    public final StringPath status = createString("status");

    public final BooleanPath supportsHspda = createBoolean("supportsHspda");

    public final StringPath systemType = createString("systemType");

    public final StringPath transmissionStandard = createString("transmissionStandard");

    public final EnumPath<NpsNetwork.WdmLinkCapacity> wdmLinkCapacity = createEnum("wdmLinkCapacity", NpsNetwork.WdmLinkCapacity.class);

    public final EnumPath<NpsNetwork.WdmLinkCongestion> wdmLinkCongestion = createEnum("wdmLinkCongestion", NpsNetwork.WdmLinkCongestion.class);

    public QNpsNetwork(String variable) {
        super(NpsNetwork.class, forVariable(variable));
    }

    public QNpsNetwork(Path<? extends NpsNetwork> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNpsNetwork(PathMetadata metadata) {
        super(NpsNetwork.class, metadata);
    }

}

