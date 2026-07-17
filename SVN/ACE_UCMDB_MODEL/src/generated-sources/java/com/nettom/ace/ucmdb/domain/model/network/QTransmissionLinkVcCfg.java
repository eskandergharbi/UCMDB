package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTransmissionLinkVcCfg is a Querydsl query type for TransmissionLinkVcCfg
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTransmissionLinkVcCfg extends EntityPathBase<TransmissionLinkVcCfg> {

    private static final long serialVersionUID = 2045615122L;

    public static final QTransmissionLinkVcCfg transmissionLinkVcCfg = new QTransmissionLinkVcCfg("transmissionLinkVcCfg");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> index = createNumber("index", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Integer> level = createNumber("level", Integer.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> status = createNumber("status", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath trafficSource = createString("trafficSource");

    public final StringPath trLinkId = createString("trLinkId");

    public QTransmissionLinkVcCfg(String variable) {
        super(TransmissionLinkVcCfg.class, forVariable(variable));
    }

    public QTransmissionLinkVcCfg(Path<? extends TransmissionLinkVcCfg> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTransmissionLinkVcCfg(PathMetadata metadata) {
        super(TransmissionLinkVcCfg.class, metadata);
    }

}

