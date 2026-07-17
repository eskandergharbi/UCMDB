package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspfRoutingProtocol is a Querydsl query type for OspfRoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspfRoutingProtocol extends EntityPathBase<OspfRoutingProtocol> {

    private static final long serialVersionUID = -992620883L;

    public static final QOspfRoutingProtocol ospfRoutingProtocol = new QOspfRoutingProtocol("ospfRoutingProtocol");

    public final QRoutingProtocol _super = new QRoutingProtocol(this);

    public final BooleanPath asbr = createBoolean("asbr");

    public final NumberPath<Integer> bfdDetectMultipler = createNumber("bfdDetectMultipler", Integer.class);

    public final BooleanPath bfdEnable = createBoolean("bfdEnable");

    public final BooleanPath bfdFrrBinding = createBoolean("bfdFrrBinding");

    public final NumberPath<Integer> bfdMinRxInterval = createNumber("bfdMinRxInterval", Integer.class);

    public final NumberPath<Integer> bfdMinTxInterval = createNumber("bfdMinTxInterval", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath commandLine = createString("commandLine");

    public final NumberPath<Integer> defaultRouteAdvCost = createNumber("defaultRouteAdvCost", Integer.class);

    public final BooleanPath defaultRouteAdvEnable = createBoolean("defaultRouteAdvEnable");

    public final EnumPath<OspfRoutingProtocol.DefaultRouteAdvLsa> defaultRouteAdvLsa = createEnum("defaultRouteAdvLsa", OspfRoutingProtocol.DefaultRouteAdvLsa.class);

    public final BooleanPath defaultRouteAdvMatchAny = createBoolean("defaultRouteAdvMatchAny");

    public final StringPath defaultRouteAdvPolicy = createString("defaultRouteAdvPolicy");

    public final BooleanPath defaultRouteAdvSummary = createBoolean("defaultRouteAdvSummary");

    public final NumberPath<Integer> defaultRouteAdvType = createNumber("defaultRouteAdvType", Integer.class);

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final BooleanPath gracefulRestartEnabled = createBoolean("gracefulRestartEnabled");

    public final BooleanPath gracefulRestartPartial = createBoolean("gracefulRestartPartial");

    public final NumberPath<Integer> gracefulRestartPeriod = createNumber("gracefulRestartPeriod", Integer.class);

    public final BooleanPath gracefulRestartPlannedOnly = createBoolean("gracefulRestartPlannedOnly");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> importRouteCost = createNumber("importRouteCost", Integer.class);

    public final StringPath importRoutePolicy = createString("importRoutePolicy");

    public final NumberPath<Long> importRouteProcessId = createNumber("importRouteProcessId", Long.class);

    public final EnumPath<OspfRoutingProtocol.ImportRouteProtocol> importRouteProtocol = createEnum("importRouteProtocol", OspfRoutingProtocol.ImportRouteProtocol.class);

    public final NumberPath<Long> importRouteTag = createNumber("importRouteTag", Long.class);

    public final NumberPath<Integer> importRouteType = createNumber("importRouteType", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Integer> lsaArrivalHoldInterval = createNumber("lsaArrivalHoldInterval", Integer.class);

    public final NumberPath<Integer> lsaArrivalInterval = createNumber("lsaArrivalInterval", Integer.class);

    public final NumberPath<Integer> lsaArrivalMaxInterval = createNumber("lsaArrivalMaxInterval", Integer.class);

    public final NumberPath<Integer> lsaArrivalStartInterval = createNumber("lsaArrivalStartInterval", Integer.class);

    public final BooleanPath lsaOriginateEnable = createBoolean("lsaOriginateEnable");

    public final NumberPath<Integer> lsaOriginateHoldInterval = createNumber("lsaOriginateHoldInterval", Integer.class);

    public final NumberPath<Integer> lsaOriginateMaxInterval = createNumber("lsaOriginateMaxInterval", Integer.class);

    public final NumberPath<Integer> lsaOriginateOtherType = createNumber("lsaOriginateOtherType", Integer.class);

    public final NumberPath<Integer> lsaOriginateStartInterval = createNumber("lsaOriginateStartInterval", Integer.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final BooleanPath opaqueCapability = createBoolean("opaqueCapability");

    public final NumberPath<Integer> processId = createNumber("processId", Integer.class);

    public final StringPath routerId = createString("routerId");

    public final StringPath silentInterface = createString("silentInterface");

    public final NumberPath<Integer> spfSceduleHoldInterval = createNumber("spfSceduleHoldInterval", Integer.class);

    public final NumberPath<Integer> spfSceduleInterval = createNumber("spfSceduleInterval", Integer.class);

    public final NumberPath<Integer> spfSceduleMaxInterval = createNumber("spfSceduleMaxInterval", Integer.class);

    public final NumberPath<Integer> spfSceduleMillisecond = createNumber("spfSceduleMillisecond", Integer.class);

    public final NumberPath<Integer> spfSceduleStartInterval = createNumber("spfSceduleStartInterval", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final StringPath vpn = createString("vpn");

    public QOspfRoutingProtocol(String variable) {
        super(OspfRoutingProtocol.class, forVariable(variable));
    }

    public QOspfRoutingProtocol(Path<? extends OspfRoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspfRoutingProtocol(PathMetadata metadata) {
        super(OspfRoutingProtocol.class, metadata);
    }

}

