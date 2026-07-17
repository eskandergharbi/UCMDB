package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCsServiceForVersion is a Querydsl query type for CsServiceForVersion
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCsServiceForVersion extends EntityPathBase<CsServiceForVersion> {

    private static final long serialVersionUID = 755768660L;

    public static final QCsServiceForVersion csServiceForVersion = new QCsServiceForVersion("csServiceForVersion");

    public final BooleanPath halfRateSupported = createBoolean("halfRateSupported");

    public final StringPath id = createString("id");

    public final StringPath mobileType = createString("mobileType");

    public final StringPath name = createString("name");

    public final StringPath service4Network = createString("service4Network");

    public final StringPath trafficMapFile1800Mhz = createString("trafficMapFile1800Mhz");

    public final StringPath trafficMapFile3G = createString("trafficMapFile3G");

    public final StringPath trafficMapFile900Mhz = createString("trafficMapFile900Mhz");

    public final NumberPath<Float> trafficScaleFactor = createNumber("trafficScaleFactor", Float.class);

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Float> zBearerType = createNumber("zBearerType", Float.class);

    public QCsServiceForVersion(String variable) {
        super(CsServiceForVersion.class, forVariable(variable));
    }

    public QCsServiceForVersion(Path<? extends CsServiceForVersion> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCsServiceForVersion(PathMetadata metadata) {
        super(CsServiceForVersion.class, metadata);
    }

}

