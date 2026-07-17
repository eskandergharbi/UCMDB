package com.nettom.ace.ucmdb.domain.model.hibernate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAntennaOnSite is a Querydsl query type for AntennaOnSite
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennaOnSite extends EntityPathBase<AntennaOnSite> {

    private static final long serialVersionUID = -173133050L;

    public static final QAntennaOnSite antennaOnSite = new QAntennaOnSite("antennaOnSite");

    public final StringPath antenna = createString("antenna");

    public final StringPath antennacfg = createString("antennacfg");

    public final StringPath antennaHeight = createString("antennaHeight");

    public final StringPath antennaSideArm = createString("antennaSideArm");

    public final StringPath antennaSupport = createString("antennaSupport");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath installationNote = createString("installationNote");

    public final StringPath name = createString("name");

    public final StringPath RFID = createString("RFID");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath site = createString("site");

    public final StringPath versionId = createString("versionId");

    public QAntennaOnSite(String variable) {
        super(AntennaOnSite.class, forVariable(variable));
    }

    public QAntennaOnSite(Path<? extends AntennaOnSite> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAntennaOnSite(PathMetadata metadata) {
        super(AntennaOnSite.class, metadata);
    }

}

