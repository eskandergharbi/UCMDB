package com.nettom.ace.ucmdb.domain.model.autoimporter;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNetworkElementDump is a Querydsl query type for NetworkElementDump
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNetworkElementDump extends EntityPathBase<NetworkElementDump> {

    private static final long serialVersionUID = 1168357896L;

    public static final QNetworkElementDump networkElementDump = new QNetworkElementDump("networkElementDump");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final BooleanPath checkedIn = createBoolean("checkedIn");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final DateTimePath<java.time.LocalDateTime> fileChangeDate = createDateTime("fileChangeDate", java.time.LocalDateTime.class);

    public final StringPath filePath = createString("filePath");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QNetworkElementDump(String variable) {
        super(NetworkElementDump.class, forVariable(variable));
    }

    public QNetworkElementDump(Path<? extends NetworkElementDump> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNetworkElementDump(PathMetadata metadata) {
        super(NetworkElementDump.class, metadata);
    }

}

