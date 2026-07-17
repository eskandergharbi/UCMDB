package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRegistrationArea is a Querydsl query type for RegistrationArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRegistrationArea extends EntityPathBase<RegistrationArea> {

    private static final long serialVersionUID = -989690204L;

    public static final QRegistrationArea registrationArea = new QRegistrationArea("registrationArea");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath objectId = createString("objectId");

    public final StringPath rac = createString("rac");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QRegistrationArea(String variable) {
        super(RegistrationArea.class, forVariable(variable));
    }

    public QRegistrationArea(Path<? extends RegistrationArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRegistrationArea(PathMetadata metadata) {
        super(RegistrationArea.class, metadata);
    }

}

