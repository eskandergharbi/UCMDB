package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGsmGgsn is a Querydsl query type for GsmGgsn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGsmGgsn extends EntityPathBase<GsmGgsn> {

    private static final long serialVersionUID = -1935677912L;

    public static final QGsmGgsn gsmGgsn = new QGsmGgsn("gsmGgsn");

    public final com.nettom.ace.ucmdb.domain.model.network.QGgsn _super = new com.nettom.ace.ucmdb.domain.model.network.QGgsn(this);

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final NumberPath<Float> gprsDlTrputSimulation100 = _super.gprsDlTrputSimulation100;

    //inherited
    public final NumberPath<Float> gprsDlTrputSimulation95 = _super.gprsDlTrputSimulation95;

    //inherited
    public final NumberPath<Float> gprsDlTrputSimulation98 = _super.gprsDlTrputSimulation98;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final NumberPath<Integer> maxNbThroughput = _super.maxNbThroughput;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers100 = _super.nbSimActiveGprsUsers100;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers95 = _super.nbSimActiveGprsUsers95;

    //inherited
    public final NumberPath<Long> nbSimActiveGprsUsers98 = _super.nbSimActiveGprsUsers98;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers100 = _super.nbSimHsdpaUsers100;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers95 = _super.nbSimHsdpaUsers95;

    //inherited
    public final NumberPath<Long> nbSimHsdpaUsers98 = _super.nbSimHsdpaUsers98;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers100 = _super.nbSimUmtsPsUsers100;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers95 = _super.nbSimUmtsPsUsers95;

    //inherited
    public final NumberPath<Long> nbSimUmtsPsUsers98 = _super.nbSimUmtsPsUsers98;

    //inherited
    public final StringPath objectId = _super.objectId;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate = _super.provisionedDate;

    //inherited
    public final NumberPath<Float> psDlTrput100 = _super.psDlTrput100;

    //inherited
    public final NumberPath<Float> psDlTrput95 = _super.psDlTrput95;

    //inherited
    public final NumberPath<Float> psDlTrput98 = _super.psDlTrput98;

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final StringPath type = _super.type;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QGsmGgsn(String variable) {
        super(GsmGgsn.class, forVariable(variable));
    }

    public QGsmGgsn(Path<? extends GsmGgsn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGsmGgsn(PathMetadata metadata) {
        super(GsmGgsn.class, metadata);
    }

}

