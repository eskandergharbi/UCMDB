package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QIsisRoutingProtocol is a Querydsl query type for IsisRoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIsisRoutingProtocol extends EntityPathBase<IsisRoutingProtocol> {

    private static final long serialVersionUID = 849000051L;

    public static final QIsisRoutingProtocol isisRoutingProtocol = new QIsisRoutingProtocol("isisRoutingProtocol");

    public final BooleanPath anyIs = createBoolean("anyIs");

    public final EnumPath<IsisRoutingProtocol.AuthenticationPacket> areaAthModeAthPackets = createEnum("areaAthModeAthPackets", IsisRoutingProtocol.AuthenticationPacket.class);

    public final EnumPath<IsisRoutingProtocol.AuthenticationPasswordType> areaAthModeAthPWType = createEnum("areaAthModeAthPWType", IsisRoutingProtocol.AuthenticationPasswordType.class);

    public final StringPath areaAthModePassword = createString("areaAthModePassword");

    public final EnumPath<IsisRoutingProtocol.PasswordType> areaAthModePWType = createEnum("areaAthModePWType", IsisRoutingProtocol.PasswordType.class);

    public final BooleanPath autoCostEnabled = createBoolean("autoCostEnabled");

    public final NumberPath<Long> bandwidthReference = createNumber("bandwidthReference", Long.class);

    public final NumberPath<Integer> bfdAllInterfaceDetectMultip = createNumber("bfdAllInterfaceDetectMultip", Integer.class);

    public final BooleanPath bfdAllInterfaceEnabled = createBoolean("bfdAllInterfaceEnabled");

    public final BooleanPath bfdAllInterfaceFrrBinding = createBoolean("bfdAllInterfaceFrrBinding");

    public final NumberPath<Integer> bfdAllInterfaceMinRxInterval = createNumber("bfdAllInterfaceMinRxInterval", Integer.class);

    public final NumberPath<Integer> bfdAllInterfaceMinTxInterval = createNumber("bfdAllInterfaceMinTxInterval", Integer.class);

    public final NumberPath<Integer> circuitCost = createNumber("circuitCost", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> circuitDefaultLevel = createEnum("circuitDefaultLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final NumberPath<Long> circuitDefaultTag = createNumber("circuitDefaultTag", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> circuitLevel = createEnum("circuitLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final BooleanPath codeStyleRelaxSpfLimit = createBoolean("codeStyleRelaxSpfLimit");

    public final StringPath commandLine = createString("commandLine");

    public final SetPath<IsisCommand, QIsisCommand> commands = this.<IsisCommand, QIsisCommand>createSet("commands", IsisCommand.class, QIsisCommand.class, PathInits.DIRECT2);

    public final EnumPath<IsisRoutingProtocol.CostStyle> costStyle = createEnum("costStyle", IsisRoutingProtocol.CostStyle.class);

    public final NumberPath<Long> defaultRouteAdvCost = createNumber("defaultRouteAdvCost", Long.class);

    public final BooleanPath defaultRouteAdvLearning = createBoolean("defaultRouteAdvLearning");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> defaultRouteAdvLevel = createEnum("defaultRouteAdvLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final EnumPath<IsisRoutingProtocol.DefaultRouteAdvMethod> defaultRouteAdvMethod = createEnum("defaultRouteAdvMethod", IsisRoutingProtocol.DefaultRouteAdvMethod.class);

    public final StringPath defaultRouteAdvPolicy = createString("defaultRouteAdvPolicy");

    public final NumberPath<Long> defaultRouteAdvTag = createNumber("defaultRouteAdvTag", Long.class);

    public final StringPath description = createString("description");

    public final EnumPath<IsisRoutingProtocol.AuthenticationPacket> domainAthModeAthPackets = createEnum("domainAthModeAthPackets", IsisRoutingProtocol.AuthenticationPacket.class);

    public final EnumPath<IsisRoutingProtocol.AuthenticationPasswordType> domainAthModeAthPasswordType = createEnum("domainAthModeAthPasswordType", IsisRoutingProtocol.AuthenticationPasswordType.class);

    public final StringPath domainAthModePassword = createString("domainAthModePassword");

    public final EnumPath<IsisRoutingProtocol.PasswordType> domainAthModePasswordType = createEnum("domainAthModePasswordType", IsisRoutingProtocol.PasswordType.class);

    public final StringPath filterPolicyEXAclName = createString("filterPolicyEXAclName");

    public final NumberPath<Integer> filterPolicyEXAclNumber = createNumber("filterPolicyEXAclNumber", Integer.class);

    public final StringPath filterPolicyEXIpPrefixName = createString("filterPolicyEXIpPrefixName");

    public final NumberPath<Integer> filterPolicyEXProcessId = createNumber("filterPolicyEXProcessId", Integer.class);

    public final EnumPath<IsisRoutingProtocol.FilterPolicyProtocol> filterPolicyEXProtocol = createEnum("filterPolicyEXProtocol", IsisRoutingProtocol.FilterPolicyProtocol.class);

    public final StringPath filterPolicyEXRoutePolicy = createString("filterPolicyEXRoutePolicy");

    public final StringPath filterPolicyIMAclName = createString("filterPolicyIMAclName");

    public final NumberPath<Integer> filterPolicyIMAclNumber = createNumber("filterPolicyIMAclNumber", Integer.class);

    public final StringPath filterPolicyIMIpPrefixName = createString("filterPolicyIMIpPrefixName");

    public final StringPath filterPolicyIMRoutePolicy = createString("filterPolicyIMRoutePolicy");

    public final NumberPath<Integer> flashFloodInterval = createNumber("flashFloodInterval", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> flashFloodLevel = createEnum("flashFloodLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final NumberPath<Integer> flashFloodLspCount = createNumber("flashFloodLspCount", Integer.class);

    public final BooleanPath frrEnable = createBoolean("frrEnable");

    public final StringPath frrRoutePolicy = createString("frrRoutePolicy");

    public final BooleanPath gracefulRestartEnable = createBoolean("gracefulRestartEnable");

    public final NumberPath<Integer> gracefulRestartInternalValue = createNumber("gracefulRestartInternalValue", Integer.class);

    public final BooleanPath gracefulRestartSuppressSa = createBoolean("gracefulRestartSuppressSa");

    public final StringPath id = createString("id");

    public final NumberPath<Long> importRouteCost = createNumber("importRouteCost", Long.class);

    public final EnumPath<IsisRoutingProtocol.CostType> importRouteCostType = createEnum("importRouteCostType", IsisRoutingProtocol.CostType.class);

    public final BooleanPath importRouteInheritCost = createBoolean("importRouteInheritCost");

    public final StringPath importRouteIsisAclName = createString("importRouteIsisAclName");

    public final NumberPath<Integer> importRouteIsisAclNumber = createNumber("importRouteIsisAclNumber", Integer.class);

    public final StringPath importRouteIsisIpPrefixName = createString("importRouteIsisIpPrefixName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.IsisLevelIntoLevel> importRouteIsisLevel = createEnum("importRouteIsisLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.IsisLevelIntoLevel.class);

    public final StringPath importRouteIsisPolicy = createString("importRouteIsisPolicy");

    public final NumberPath<Long> importRouteIsisTag = createNumber("importRouteIsisTag", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> importRouteLevel = createEnum("importRouteLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final StringPath importRoutePolicy = createString("importRoutePolicy");

    public final NumberPath<Integer> importRouteProcessId = createNumber("importRouteProcessId", Integer.class);

    public final EnumPath<IsisRoutingProtocol.FilterPolicyProtocol> importRouteProtocol = createEnum("importRouteProtocol", IsisRoutingProtocol.FilterPolicyProtocol.class);

    public final NumberPath<Long> importRouteTag = createNumber("importRouteTag", Long.class);

    public final SetPath<IsisPreference, QIsisPreference> isisPreferences = this.<IsisPreference, QIsisPreference>createSet("isisPreferences", IsisPreference.class, QIsisPreference.class, PathInits.DIRECT2);

    public final StringPath isName = createString("isName");

    public final BooleanPath isNetUsed = createBoolean("isNetUsed");

    public final BooleanPath localMtEnabled = createBoolean("localMtEnabled");

    public final StringPath localMtFilterAclIpName = createString("localMtFilterAclIpName");

    public final StringPath localMtFilterAclName = createString("localMtFilterAclName");

    public final NumberPath<Integer> localMtFilterAclNumber = createNumber("localMtFilterAclNumber", Integer.class);

    public final StringPath logPeerChange = createString("logPeerChange");

    public final BooleanPath logPeerChangeEnabled = createBoolean("logPeerChangeEnabled");

    public final BooleanPath logPeerChangeTopology = createBoolean("logPeerChangeTopology");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> loopFreeAlternateLevel = createEnum("loopFreeAlternateLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> lspFragmentExtendLevel = createEnum("lspFragmentExtendLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final EnumPath<IsisRoutingProtocol.LspFragmentExtendMode> lspFragmentExtendMode = createEnum("lspFragmentExtendMode", IsisRoutingProtocol.LspFragmentExtendMode.class);

    public final NumberPath<Integer> lspLenghtMaxSize = createNumber("lspLenghtMaxSize", Integer.class);

    public final EnumPath<IsisRoutingProtocol.LspLenghtType> lspLenghtType = createEnum("lspLenghtType", IsisRoutingProtocol.LspLenghtType.class);

    public final NumberPath<Integer> maximumLoadBalancingNumber = createNumber("maximumLoadBalancingNumber", Integer.class);

    public final SetPath<IsisNextHop, QIsisNextHop> nextHops = this.<IsisNextHop, QIsisNextHop>createSet("nextHops", IsisNextHop.class, QIsisNextHop.class, PathInits.DIRECT2);

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath nsap = createString("nsap");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> possibleLevel = createEnum("possibleLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final EnumPath<IsisRoutingProtocol.PrefixPriority> prefixPriority = createEnum("prefixPriority", IsisRoutingProtocol.PrefixPriority.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> prefixPriorityLevel = createEnum("prefixPriorityLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final StringPath prefixPriorityName = createString("prefixPriorityName");

    public final NumberPath<Long> prefixPriorityTag = createNumber("prefixPriorityTag", Long.class);

    public final NumberPath<Integer> processId = createNumber("processId", Integer.class);

    public final StringPath routerId = createString("routerId");

    public final EnumPath<IsisRoutingProtocol.OverLoadAllow> setOverLoadAllow = createEnum("setOverLoadAllow", IsisRoutingProtocol.OverLoadAllow.class);

    public final NumberPath<Integer> setOverLoadNbrSysId = createNumber("setOverLoadNbrSysId", Integer.class);

    public final BooleanPath setOverLoadStartUp = createBoolean("setOverLoadStartUp");

    public final NumberPath<Integer> setOverLoadTimeOut1 = createNumber("setOverLoadTimeOut1", Integer.class);

    public final NumberPath<Integer> setOverLoadTimeOut2 = createNumber("setOverLoadTimeOut2", Integer.class);

    public final BooleanPath setOverLoadWaitForBgp = createBoolean("setOverLoadWaitForBgp");

    public final BooleanPath snpAgentEnabled = createBoolean("snpAgentEnabled");

    public final BooleanPath snpAgentIsisAthFailure = createBoolean("snpAgentIsisAthFailure");

    public final BooleanPath snpAgentIsisAthTypeFailure = createBoolean("snpAgentIsisAthTypeFailure");

    public final BooleanPath snpAgentIsisAttempt = createBoolean("snpAgentIsisAttempt");

    public final BooleanPath snpAgentIsisChang = createBoolean("snpAgentIsisChang");

    public final BooleanPath snpAgentIsisCorrupted = createBoolean("snpAgentIsisCorrupted");

    public final BooleanPath snpAgentIsisDBOverLoad = createBoolean("snpAgentIsisDBOverLoad");

    public final BooleanPath snpAgentIsisDlenMismatch = createBoolean("snpAgentIsisDlenMismatch");

    public final BooleanPath snpAgentIsisLspTool = createBoolean("snpAgentIsisLspTool");

    public final BooleanPath snpAgentIsisManualAddress = createBoolean("snpAgentIsisManualAddress");

    public final BooleanPath snpAgentIsisMaxAddress = createBoolean("snpAgentIsisMaxAddress");

    public final BooleanPath snpAgentIsisMisMatch = createBoolean("snpAgentIsisMisMatch");

    public final BooleanPath snpAgentIsisOrigLsp = createBoolean("snpAgentIsisOrigLsp");

    public final BooleanPath snpAgentIsisOwnLsp = createBoolean("snpAgentIsisOwnLsp");

    public final BooleanPath snpAgentIsisProtocolSupport = createBoolean("snpAgentIsisProtocolSupport");

    public final BooleanPath snpAgentIsisRegected = createBoolean("snpAgentIsisRegected");

    public final BooleanPath snpAgentIsisSequenceNumber = createBoolean("snpAgentIsisSequenceNumber");

    public final BooleanPath snpAgentIsisVersionSkew = createBoolean("snpAgentIsisVersionSkew");

    public final StringPath snpAgentTrapName = createString("snpAgentTrapName");

    public final NumberPath<Integer> spfDurationTime = createNumber("spfDurationTime", Integer.class);

    public final NumberPath<Integer> spfPriority = createNumber("spfPriority", Integer.class);

    public final StringPath subDomain = createString("subDomain");

    public final BooleanPath summaryAvoidFeedBack = createBoolean("summaryAvoidFeedBack");

    public final BooleanPath summaryGenerateNullRoute = createBoolean("summaryGenerateNullRoute");

    public final StringPath summaryIpAddress = createString("summaryIpAddress");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> summaryLevel = createEnum("summaryLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final StringPath summaryMask = createString("summaryMask");

    public final NumberPath<Long> summaryTag = createNumber("summaryTag", Long.class);

    public final NumberPath<Long> timerLspGenerationIncrInterval = createNumber("timerLspGenerationIncrInterval", Long.class);

    public final NumberPath<Long> timerLspGenerationInitInterval = createNumber("timerLspGenerationInitInterval", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> timerLspGenerationLevel = createEnum("timerLspGenerationLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final NumberPath<Integer> timerLspGenerationMaxInterval = createNumber("timerLspGenerationMaxInterval", Integer.class);

    public final NumberPath<Integer> timerLspMaxAge = createNumber("timerLspMaxAge", Integer.class);

    public final NumberPath<Integer> timerLspRefresh = createNumber("timerLspRefresh", Integer.class);

    public final NumberPath<Integer> timerSpfIncrInterval = createNumber("timerSpfIncrInterval", Integer.class);

    public final NumberPath<Integer> timerSpfInitInterval = createNumber("timerSpfInitInterval", Integer.class);

    public final NumberPath<Integer> timerSpfMaxInterval = createNumber("timerSpfMaxInterval", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> trafficEngLevel = createEnum("trafficEngLevel", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath virtualSystem = createString("virtualSystem");

    public final StringPath vpn = createString("vpn");

    public QIsisRoutingProtocol(String variable) {
        super(IsisRoutingProtocol.class, forVariable(variable));
    }

    public QIsisRoutingProtocol(Path<? extends IsisRoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIsisRoutingProtocol(PathMetadata metadata) {
        super(IsisRoutingProtocol.class, metadata);
    }

}

