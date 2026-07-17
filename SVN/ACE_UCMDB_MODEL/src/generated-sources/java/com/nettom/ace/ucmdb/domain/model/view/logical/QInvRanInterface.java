package com.nettom.ace.ucmdb.domain.model.view.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRanInterface is a Querydsl query type for InvRanInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRanInterface extends EntityPathBase<InvRanInterface> {

    private static final long serialVersionUID = -2057509852L;

    public static final QInvRanInterface invRanInterface = new QInvRanInterface("invRanInterface");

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

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath node1Id = createString("node1Id");

    public final StringPath node1Name = createString("node1Name");

    public final StringPath node1Type = createString("node1Type");

    public final StringPath node2Id = createString("node2Id");

    public final StringPath node2Name = createString("node2Name");

    public final StringPath node2Type = createString("node2Type");

    public final StringPath participant1Id = createString("participant1Id");

    public final StringPath participant2Id = createString("participant2Id");

    public final NumberPath<Integer> rxbw = createNumber("rxbw", Integer.class);

    public final StringPath statusName = createString("statusName");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology.class);

    public final NumberPath<Integer> txbw = createNumber("txbw", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.InterfacesTypes> type = createEnum("type", com.nettom.ace.ucmdb.domain.model.InterfacesTypes.class);

    public final StringPath versionId = createString("versionId");

    public QInvRanInterface(String variable) {
        super(InvRanInterface.class, forVariable(variable));
    }

    public QInvRanInterface(Path<? extends InvRanInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRanInterface(PathMetadata metadata) {
        super(InvRanInterface.class, metadata);
    }

}

