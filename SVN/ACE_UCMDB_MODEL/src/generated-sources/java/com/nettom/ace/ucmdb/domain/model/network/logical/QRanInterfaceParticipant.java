package com.nettom.ace.ucmdb.domain.model.network.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRanInterfaceParticipant is a Querydsl query type for RanInterfaceParticipant
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRanInterfaceParticipant extends EntityPathBase<RanInterfaceParticipant> {

    private static final long serialVersionUID = -816648243L;

    public static final QRanInterfaceParticipant ranInterfaceParticipant = new QRanInterfaceParticipant("ranInterfaceParticipant");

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

    public final StringPath interfaceRef = createString("interfaceRef");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nextHopIp = createString("nextHopIp");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QRanInterfaceParticipant(String variable) {
        super(RanInterfaceParticipant.class, forVariable(variable));
    }

    public QRanInterfaceParticipant(Path<? extends RanInterfaceParticipant> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRanInterfaceParticipant(PathMetadata metadata) {
        super(RanInterfaceParticipant.class, metadata);
    }

}

