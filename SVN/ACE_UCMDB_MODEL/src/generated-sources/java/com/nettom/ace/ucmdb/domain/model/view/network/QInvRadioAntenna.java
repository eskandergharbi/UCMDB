package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRadioAntenna is a Querydsl query type for InvRadioAntenna
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRadioAntenna extends EntityPathBase<InvRadioAntenna> {

    private static final long serialVersionUID = 1934759543L;

    public static final QInvRadioAntenna invRadioAntenna = new QInvRadioAntenna("invRadioAntenna");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath antennaSupport = createString("antennaSupport");

    public final NumberPath<Float> azimuth = createNumber("azimuth", Float.class);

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

    public final NumberPath<Float> landHeight = createNumber("landHeight", Float.class);

    public final NumberPath<Float> mechanicalDowntilt = createNumber("mechanicalDowntilt", Float.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath radioAntennaType = createString("radioAntennaType");

    public final NumberPath<Long> sector = createNumber("sector", Long.class);

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Float> surfaceHeight = createNumber("surfaceHeight", Float.class);

    public final StringPath versionId = createString("versionId");

    public final EnumPath<InvRadioAntenna.RadioVisibility> visibility = createEnum("visibility", InvRadioAntenna.RadioVisibility.class);

    public final NumberPath<Float> vswr = createNumber("vswr", Float.class);

    public QInvRadioAntenna(String variable) {
        super(InvRadioAntenna.class, forVariable(variable));
    }

    public QInvRadioAntenna(Path<? extends InvRadioAntenna> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRadioAntenna(PathMetadata metadata) {
        super(InvRadioAntenna.class, metadata);
    }

}

