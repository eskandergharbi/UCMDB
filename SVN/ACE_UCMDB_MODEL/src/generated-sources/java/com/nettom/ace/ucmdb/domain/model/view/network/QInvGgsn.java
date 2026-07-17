package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvGgsn is a Querydsl query type for InvGgsn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvGgsn extends EntityPathBase<InvGgsn> {

    private static final long serialVersionUID = -1468960086L;

    public static final QInvGgsn invGgsn = new QInvGgsn("invGgsn");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath dType = createString("dType");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Float> gprsDlTrputSimulation100 = createNumber("gprsDlTrputSimulation100", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation95 = createNumber("gprsDlTrputSimulation95", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation98 = createNumber("gprsDlTrputSimulation98", Float.class);

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Integer> maxNbThroughput = createNumber("maxNbThroughput", Integer.class);

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbSimActiveGprsUsers100 = createNumber("nbSimActiveGprsUsers100", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers95 = createNumber("nbSimActiveGprsUsers95", Long.class);

    public final NumberPath<Long> nbSimActiveGprsUsers98 = createNumber("nbSimActiveGprsUsers98", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers100 = createNumber("nbSimHsdpaUsers100", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers95 = createNumber("nbSimHsdpaUsers95", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers98 = createNumber("nbSimHsdpaUsers98", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers100 = createNumber("nbSimUmtsPsUsers100", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers95 = createNumber("nbSimUmtsPsUsers95", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers98 = createNumber("nbSimUmtsPsUsers98", Long.class);

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> psDlTrput100 = createNumber("psDlTrput100", Float.class);

    public final NumberPath<Float> psDlTrput95 = createNumber("psDlTrput95", Float.class);

    public final NumberPath<Float> psDlTrput98 = createNumber("psDlTrput98", Float.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvGgsn(String variable) {
        super(InvGgsn.class, forVariable(variable));
    }

    public QInvGgsn(Path<? extends InvGgsn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvGgsn(PathMetadata metadata) {
        super(InvGgsn.class, metadata);
    }

}

