package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGgsn is a Querydsl query type for Ggsn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGgsn extends EntityPathBase<Ggsn> {

    private static final long serialVersionUID = -1770054878L;

    public static final QGgsn ggsn = new QGgsn("ggsn");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Float> gprsDlTrputSimulation100 = createNumber("gprsDlTrputSimulation100", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation95 = createNumber("gprsDlTrputSimulation95", Float.class);

    public final NumberPath<Float> gprsDlTrputSimulation98 = createNumber("gprsDlTrputSimulation98", Float.class);

    public final StringPath id = createString("id");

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

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Float> psDlTrput100 = createNumber("psDlTrput100", Float.class);

    public final NumberPath<Float> psDlTrput95 = createNumber("psDlTrput95", Float.class);

    public final NumberPath<Float> psDlTrput98 = createNumber("psDlTrput98", Float.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QGgsn(String variable) {
        super(Ggsn.class, forVariable(variable));
    }

    public QGgsn(Path<? extends Ggsn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGgsn(PathMetadata metadata) {
        super(Ggsn.class, metadata);
    }

}

