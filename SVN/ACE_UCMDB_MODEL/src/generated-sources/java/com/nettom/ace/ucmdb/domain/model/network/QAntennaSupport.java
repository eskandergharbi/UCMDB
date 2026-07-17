package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QAntennaSupport is a Querydsl query type for AntennaSupport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennaSupport extends EntityPathBase<AntennaSupport> {

    private static final long serialVersionUID = -1393144077L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QAntennaSupport antennaSupport = new QAntennaSupport("antennaSupport");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath antennaSupportType = createString("antennaSupportType");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementNodeId = createString("elementNodeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Float> length = createNumber("length", Float.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final BooleanPath newLocation = createBoolean("newLocation");

    public final StringPath objectId = createString("objectId");

    public final com.nettom.ace.ucmdb.domain.model.QOperator owner;

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Float> weight = createNumber("weight", Float.class);

    public QAntennaSupport(String variable) {
        this(AntennaSupport.class, forVariable(variable), INITS);
    }

    public QAntennaSupport(Path<? extends AntennaSupport> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QAntennaSupport(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QAntennaSupport(PathMetadata metadata, PathInits inits) {
        this(AntennaSupport.class, metadata, inits);
    }

    public QAntennaSupport(Class<? extends AntennaSupport> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.owner = inits.isInitialized("owner") ? new com.nettom.ace.ucmdb.domain.model.QOperator(forProperty("owner")) : null;
    }

}

