package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIsisInterfaceConfiguration is a Querydsl query type for IsisInterfaceConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIsisInterfaceConfiguration extends EntityPathBase<IsisInterfaceConfiguration> {

    private static final long serialVersionUID = -274648647L;

    public static final QIsisInterfaceConfiguration isisInterfaceConfiguration = new QIsisInterfaceConfiguration("isisInterfaceConfiguration");

    public final QIpInterfaceProtocol _super = new QIpInterfaceProtocol(this);

    public final StringPath authenticationMode = createString("authenticationMode");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath circuitType = createString("circuitType");

    public final NumberPath<Integer> cost = createNumber("cost", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath isisComment = createString("isisComment");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> isisLevel = createEnum("isisLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    //inherited
    public final StringPath nepInterfaceId = _super.nepInterfaceId;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath parentInterfaceId = _super.parentInterfaceId;

    public final NumberPath<Integer> processId = createNumber("processId", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath timerHello = createString("timerHello");

    public final StringPath timerHoldingMultiplier = createString("timerHoldingMultiplier");

    public final StringPath timerLdpCost = createString("timerLdpCost");

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Long> vlanId = _super.vlanId;

    public QIsisInterfaceConfiguration(String variable) {
        super(IsisInterfaceConfiguration.class, forVariable(variable));
    }

    public QIsisInterfaceConfiguration(Path<? extends IsisInterfaceConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIsisInterfaceConfiguration(PathMetadata metadata) {
        super(IsisInterfaceConfiguration.class, metadata);
    }

}

