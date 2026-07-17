package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLogicalConnection is a Querydsl query type for LogicalConnection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalConnection extends EntityPathBase<LogicalConnection> {

    private static final long serialVersionUID = -739715264L;

    public static final QLogicalConnection logicalConnection = new QLogicalConnection("logicalConnection");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QLogicalConnection(String variable) {
        super(LogicalConnection.class, forVariable(variable));
    }

    public QLogicalConnection(Path<? extends LogicalConnection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLogicalConnection(PathMetadata metadata) {
        super(LogicalConnection.class, metadata);
    }

}

