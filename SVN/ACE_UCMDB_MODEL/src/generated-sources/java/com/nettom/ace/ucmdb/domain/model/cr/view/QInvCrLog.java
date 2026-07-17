package com.nettom.ace.ucmdb.domain.model.cr.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCrLog is a Querydsl query type for InvCrLog
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCrLog extends EntityPathBase<InvCrLog> {

    private static final long serialVersionUID = -440511115L;

    public static final QInvCrLog invCrLog = new QInvCrLog("invCrLog");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final BooleanPath backupRequired = createBoolean("backupRequired");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.cr.enums.CrBackupStatus> crBackupStatus = createEnum("crBackupStatus", com.nettom.ace.ucmdb.domain.model.cr.enums.CrBackupStatus.class);

    public final StringPath crId = createString("crId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> implEndDate = createDateTime("implEndDate", java.util.Date.class);

    public final DateTimePath<java.util.Date> implStartDate = createDateTime("implStartDate", java.util.Date.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.cr.enums.CrLogLifeCycleStatus> lifeCycleStatus = createEnum("lifeCycleStatus", com.nettom.ace.ucmdb.domain.model.cr.enums.CrLogLifeCycleStatus.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath requestor = createString("requestor");

    public final StringPath status = createString("status");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath taskDescription = createString("taskDescription");

    public final StringPath taskId = createString("taskId");

    public QInvCrLog(String variable) {
        super(InvCrLog.class, forVariable(variable));
    }

    public QInvCrLog(Path<? extends InvCrLog> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCrLog(PathMetadata metadata) {
        super(InvCrLog.class, metadata);
    }

}

