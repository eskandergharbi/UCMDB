package com.nettom.ace.ucmdb.domain.model.common.sla;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSlaConfiguration is a Querydsl query type for SlaConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSlaConfiguration extends EntityPathBase<SlaConfiguration> {

    private static final long serialVersionUID = 1150461456L;

    public static final QSlaConfiguration slaConfiguration = new QSlaConfiguration("slaConfiguration");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final EnumPath<SlaCategory> category = createEnum("category", SlaCategory.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fromTime = createString("fromTime");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.sla.enums.SlaConfigObjectType> objectType = createEnum("objectType", com.nettom.ace.ucmdb.domain.model.common.sla.enums.SlaConfigObjectType.class);

    public final StringPath shortName = createString("shortName");

    public final NumberPath<Integer> slaId = createNumber("slaId", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath toTime = createString("toTime");

    public QSlaConfiguration(String variable) {
        super(SlaConfiguration.class, forVariable(variable));
    }

    public QSlaConfiguration(Path<? extends SlaConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSlaConfiguration(PathMetadata metadata) {
        super(SlaConfiguration.class, metadata);
    }

}

