package com.nettom.ace.ucmdb.domain.model.hibernate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAntennaSideArm is a Querydsl query type for AntennaSideArm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennaSideArm extends EntityPathBase<AntennaSideArm> {

    private static final long serialVersionUID = -1944723387L;

    public static final QAntennaSideArm antennaSideArm = new QAntennaSideArm("antennaSideArm");

    public final StringPath antennaSideArmType = createString("antennaSideArmType");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath length = createString("length");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentAntenna = createString("parentAntenna");

    public final StringPath rfid = createString("rfid");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath site = createString("site");

    public final StringPath versionId = createString("versionId");

    public QAntennaSideArm(String variable) {
        super(AntennaSideArm.class, forVariable(variable));
    }

    public QAntennaSideArm(Path<? extends AntennaSideArm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAntennaSideArm(PathMetadata metadata) {
        super(AntennaSideArm.class, metadata);
    }

}

