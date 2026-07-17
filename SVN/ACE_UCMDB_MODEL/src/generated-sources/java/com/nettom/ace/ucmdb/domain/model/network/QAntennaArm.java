package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAntennaArm is a Querydsl query type for AntennaArm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennaArm extends EntityPathBase<AntennaArm> {

    private static final long serialVersionUID = 1811053440L;

    public static final QAntennaArm antennaArm = new QAntennaArm("antennaArm");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath antennaArmType = createString("antennaArmType");

    public final StringPath antennaSupport = createString("antennaSupport");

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

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath radioAntenna = createString("radioAntenna");

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QAntennaArm(String variable) {
        super(AntennaArm.class, forVariable(variable));
    }

    public QAntennaArm(Path<? extends AntennaArm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAntennaArm(PathMetadata metadata) {
        super(AntennaArm.class, metadata);
    }

}

