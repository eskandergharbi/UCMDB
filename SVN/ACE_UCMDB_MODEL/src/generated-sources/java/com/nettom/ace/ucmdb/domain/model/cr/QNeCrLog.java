package com.nettom.ace.ucmdb.domain.model.cr;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNeCrLog is a Querydsl query type for NeCrLog
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNeCrLog extends EntityPathBase<NeCrLog> {

    private static final long serialVersionUID = -355044346L;

    public static final QNeCrLog neCrLog = new QNeCrLog("neCrLog");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.cr.enums.BackupStatus> backupStatus = createEnum("backupStatus", com.nettom.ace.ucmdb.domain.model.cr.enums.BackupStatus.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath ciId = createString("ciId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.NeIdType> ciIdType = createEnum("ciIdType", com.nettom.ace.ucmdb.domain.model.NeIdType.class);

    public final StringPath crLogId = createString("crLogId");

    public final StringPath diffAttachment = createString("diffAttachment");

    public final DateTimePath<java.util.Date> diffDate = createDateTime("diffDate", java.util.Date.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath failureReason = createString("failureReason");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath neActualIp = createString("neActualIp");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.NeIdType> neActualIpType = createEnum("neActualIpType", com.nettom.ace.ucmdb.domain.model.NeIdType.class);

    public final StringPath neAliasName = createString("neAliasName");

    public final StringPath neId = createString("neId");

    public final StringPath neName = createString("neName");

    public final StringPath neObjectId = createString("neObjectId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath versionId = createString("versionId");

    public QNeCrLog(String variable) {
        super(NeCrLog.class, forVariable(variable));
    }

    public QNeCrLog(Path<? extends NeCrLog> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNeCrLog(PathMetadata metadata) {
        super(NeCrLog.class, metadata);
    }

}

