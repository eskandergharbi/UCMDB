package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPsServiceForVersion is a Querydsl query type for PsServiceForVersion
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPsServiceForVersion extends EntityPathBase<PsServiceForVersion> {

    private static final long serialVersionUID = -1632431071L;

    public static final QPsServiceForVersion psServiceForVersion = new QPsServiceForVersion("psServiceForVersion");

    public final NumberPath<Float> bitRateToGuarantee = createNumber("bitRateToGuarantee", Float.class);

    public final NumberPath<Float> category10TrafficPercentage = createNumber("category10TrafficPercentage", Float.class);

    public final NumberPath<Float> category11TrafficPercentage = createNumber("category11TrafficPercentage", Float.class);

    public final NumberPath<Float> category12TrafficPercentage = createNumber("category12TrafficPercentage", Float.class);

    public final NumberPath<Float> category13TrafficPercentage = createNumber("category13TrafficPercentage", Float.class);

    public final NumberPath<Float> category14TrafficPercentage = createNumber("category14TrafficPercentage", Float.class);

    public final NumberPath<Float> category1and2TrafficPercentage = createNumber("category1and2TrafficPercentage", Float.class);

    public final NumberPath<Float> category3and4TrafficPercentage = createNumber("category3and4TrafficPercentage", Float.class);

    public final NumberPath<Float> category5and6TrafficPercentage = createNumber("category5and6TrafficPercentage", Float.class);

    public final NumberPath<Float> category7and8TrafficPercentage = createNumber("category7and8TrafficPercentage", Float.class);

    public final NumberPath<Float> category9TrafficPercentage = createNumber("category9TrafficPercentage", Float.class);

    public final BooleanPath guaranteedBitRate = createBoolean("guaranteedBitRate");

    public final StringPath id = createString("id");

    public final NumberPath<Long> multiSlotCapability = createNumber("multiSlotCapability", Long.class);

    public final StringPath name = createString("name");

    public final StringPath service4Network = createString("service4Network");

    public final NumberPath<Long> servicePriority = createNumber("servicePriority", Long.class);

    public final NumberPath<Float> targetFER = createNumber("targetFER", Float.class);

    public final StringPath threeGMobileType = createString("threeGMobileType");

    public final StringPath trafficMapFile1800Mhz = createString("trafficMapFile1800Mhz");

    public final StringPath trafficMapFile3G = createString("trafficMapFile3G");

    public final StringPath trafficMapFile900Mhz = createString("trafficMapFile900Mhz");

    public final NumberPath<Float> trafficMapTotalTrafficBps = createNumber("trafficMapTotalTrafficBps", Float.class);

    public final NumberPath<Float> trafficScaleFactor = createNumber("trafficScaleFactor", Float.class);

    public final StringPath twoGMobileType = createString("twoGMobileType");

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Long> zBearerType = createNumber("zBearerType", Long.class);

    public QPsServiceForVersion(String variable) {
        super(PsServiceForVersion.class, forVariable(variable));
    }

    public QPsServiceForVersion(Path<? extends PsServiceForVersion> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPsServiceForVersion(PathMetadata metadata) {
        super(PsServiceForVersion.class, metadata);
    }

}

