package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLogicalConnectionParticipant is a Querydsl query type for LogicalConnectionParticipant
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalConnectionParticipant extends EntityPathBase<LogicalConnectionParticipant> {

    private static final long serialVersionUID = -628377645L;

    public static final QLogicalConnectionParticipant logicalConnectionParticipant = new QLogicalConnectionParticipant("logicalConnectionParticipant");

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

    public final StringPath instanceId = createString("instanceId");

    public final StringPath logicalConnection = createString("logicalConnection");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QLogicalConnectionParticipant(String variable) {
        super(LogicalConnectionParticipant.class, forVariable(variable));
    }

    public QLogicalConnectionParticipant(Path<? extends LogicalConnectionParticipant> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLogicalConnectionParticipant(PathMetadata metadata) {
        super(LogicalConnectionParticipant.class, metadata);
    }

}

