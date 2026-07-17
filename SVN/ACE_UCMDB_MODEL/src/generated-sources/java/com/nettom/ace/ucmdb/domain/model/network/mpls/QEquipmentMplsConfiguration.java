package com.nettom.ace.ucmdb.domain.model.network.mpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QEquipmentMplsConfiguration is a Querydsl query type for EquipmentMplsConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEquipmentMplsConfiguration extends EntityPathBase<EquipmentMplsConfiguration> {

    private static final long serialVersionUID = -831565637L;

    public static final QEquipmentMplsConfiguration equipmentMplsConfiguration = new QEquipmentMplsConfiguration("equipmentMplsConfiguration");

    public final StringPath autoFrrLspTriggeIpPrefixName = createString("autoFrrLspTriggeIpPrefixName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsLspTriggerPolicy> autoFrrLspTriggerType = createEnum("autoFrrLspTriggerType", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsLspTriggerPolicy.class);

    public final NumberPath<Integer> basicRestartTime = createNumber("basicRestartTime", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.BfdSessions> bfdSessions = createEnum("bfdSessions", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.BfdSessions.class);

    public final StringPath commandLine = createString("commandLine");

    public final NumberPath<Long> ct4 = createNumber("ct4", Long.class);

    public final NumberPath<Long> ct5 = createNumber("ct5", Long.class);

    public final NumberPath<Long> ct6 = createNumber("ct6", Long.class);

    public final NumberPath<Long> ct7 = createNumber("ct7", Long.class);

    public final StringPath dumpsScript = createString("dumpsScript");

    public final BooleanPath enableBandwidth = createBoolean("enableBandwidth");

    public final BooleanPath enableGracefulRestart = createBoolean("enableGracefulRestart");

    public final BooleanPath enableMpls = createBoolean("enableMpls");

    public final BooleanPath enableMplsBfd = createBoolean("enableMplsBfd");

    public final BooleanPath enableMplsL2Vpn = createBoolean("enableMplsL2Vpn");

    public final BooleanPath enableMplsLdp = createBoolean("enableMplsLdp");

    public final BooleanPath enableMplsTe = createBoolean("enableMplsTe");

    public final BooleanPath enableMplsTeBfd = createBoolean("enableMplsTeBfd");

    public final StringPath id = createString("id");

    public final StringPath ldpLsrId = createString("ldpLsrId");

    public final StringPath listName = createString("listName");

    public final StringPath lspTriggeIpPrefixName = createString("lspTriggeIpPrefixName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsLspTriggerPolicy> lspTriggerType = createEnum("lspTriggerType", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsLspTriggerPolicy.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsTeMetricType> metric = createEnum("metric", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsTeMetricType.class);

    public final NumberPath<Integer> mplsBfdDetectMltiplier = createNumber("mplsBfdDetectMltiplier", Integer.class);

    public final NumberPath<Integer> mplsBfdMinRxInterval = createNumber("mplsBfdMinRxInterval", Integer.class);

    public final NumberPath<Integer> mplsBfdMinTxInterval = createNumber("mplsBfdMinTxInterval", Integer.class);

    public final StringPath mplsLsrId = createString("mplsLsrId");

    public final BooleanPath mplsPassive = createBoolean("mplsPassive");

    public final BooleanPath mplsRsvpTe = createBoolean("mplsRsvpTe");

    public final BooleanPath mplsRsvpTeHello = createBoolean("mplsRsvpTeHello");

    public final BooleanPath mplsRsvpTeHelloFullGr = createBoolean("mplsRsvpTeHelloFullGr");

    public final NumberPath<Integer> mplsRsvpTeKeepMultiplier = createNumber("mplsRsvpTeKeepMultiplier", Integer.class);

    public final NumberPath<Integer> mplsRsvpTeTimerHello = createNumber("mplsRsvpTeTimerHello", Integer.class);

    public final BooleanPath mplsTeAutoFrr = createBoolean("mplsTeAutoFrr");

    public final NumberPath<Integer> mplsTeBfdDetectMltiplier = createNumber("mplsTeBfdDetectMltiplier", Integer.class);

    public final NumberPath<Integer> mplsTeBfdMinRxInterval = createNumber("mplsTeBfdMinRxInterval", Integer.class);

    public final NumberPath<Integer> mplsTeBfdMinTxInterval = createNumber("mplsTeBfdMinTxInterval", Integer.class);

    public final BooleanPath mplsTeCspf = createBoolean("mplsTeCspf");

    public final BooleanPath mplsTePathSelectionPverload = createBoolean("mplsTePathSelectionPverload");

    public final StringPath nextHopAddress = createString("nextHopAddress");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath outgoingInterface = createString("outgoingInterface");

    public final StringPath remotePeerName = createString("remotePeerName");

    public final NumberPath<Integer> timeNeighborLiveness = createNumber("timeNeighborLiveness", Integer.class);

    public final NumberPath<Integer> timerHelloHoldInterval = createNumber("timerHelloHoldInterval", Integer.class);

    public final NumberPath<Integer> timerReconnect = createNumber("timerReconnect", Integer.class);

    public final NumberPath<Integer> timerRecovery = createNumber("timerRecovery", Integer.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vpnInstance = createString("vpnInstance");

    public QEquipmentMplsConfiguration(String variable) {
        super(EquipmentMplsConfiguration.class, forVariable(variable));
    }

    public QEquipmentMplsConfiguration(Path<? extends EquipmentMplsConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEquipmentMplsConfiguration(PathMetadata metadata) {
        super(EquipmentMplsConfiguration.class, metadata);
    }

}

