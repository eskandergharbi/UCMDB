package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLogicalInterface is a Querydsl query type for LogicalInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalInterface extends EntityPathBase<LogicalInterface> {

    private static final long serialVersionUID = 2039438779L;

    public static final QLogicalInterface logicalInterface = new QLogicalInterface("logicalInterface");

    public final QAbstractInterface _super = new QAbstractInterface(this);

    //inherited
    public final NumberPath<Float> actualDemandsMbps = _super.actualDemandsMbps;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus> adminStatus = _super.adminStatus;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType> authentication = _super.authentication;

    //inherited
    public final StringPath authenticationKey = _super.authenticationKey;

    //inherited
    public final StringPath commandLine = _super.commandLine;

    //inherited
    public final EnumPath<CPOSChannelType> cposChannelType = _super.cposChannelType;

    //inherited
    public final StringPath CVlanId = _super.CVlanId;

    //inherited
    public final NumberPath<Integer> delay = _super.delay;

    //inherited
    public final StringPath description = _super.description;

    public final StringPath destination = createString("destination");

    public final BooleanPath deviceManagement = createBoolean("deviceManagement");

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

    //inherited
    public final BooleanPath enableHello = _super.enableHello;

    //inherited
    public final BooleanPath enableMplsConfiguration = _super.enableMplsConfiguration;

    //inherited
    public final BooleanPath enableMplsLdp = _super.enableMplsLdp;

    //inherited
    public final BooleanPath enableMplsTe = _super.enableMplsTe;

    //inherited
    public final NumberPath<Integer> enableMtu = _super.enableMtu;

    //inherited
    public final BooleanPath hasSubInterface = _super.hasSubInterface;

    //inherited
    public final StringPath id = _super.id;

    public final StringPath interfaceId = createString("interfaceId");

    //inherited
    public final StringPath interfaceName = _super.interfaceName;

    //inherited
    public final StringPath ipData = _super.ipData;

    //inherited
    public final StringPath ipDataV6 = _super.ipDataV6;

    //inherited
    public final StringPath keychainName = _super.keychainName;

    //inherited
    public final StringPath linkLocalAddress = _super.linkLocalAddress;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType> logicalInterfaceType = createEnum("logicalInterfaceType", com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType.class);

    public final StringPath metric = createString("metric");

    //inherited
    public final NumberPath<Integer> mplsl2vcId = _super.mplsl2vcId;

    //inherited
    public final StringPath mplsL2vcIp = _super.mplsL2vcIp;

    //inherited
    public final BooleanPath mplsTsvpTe = _super.mplsTsvpTe;

    public final StringPath nodeId = createString("nodeId");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = _super.nodeState;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType> ospfType = createEnum("ospfType", com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType.class);

    public final StringPath path = createString("path");

    //inherited
    public final StringPath physicalAddress = _super.physicalAddress;

    public final StringPath policy = createString("policy");

    //inherited
    public final StringPath portChannelId = _super.portChannelId;

    public final StringPath portChannelIndex = createString("portChannelIndex");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode> portChannelMode = _super.portChannelMode;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> possibleLevel = _super.possibleLevel;

    public final StringPath protocol = createString("protocol");

    //inherited
    public final StringPath realPortName = _super.realPortName;

    //inherited
    public final StringPath routeMap = _super.routeMap;

    public final StringPath versionId = createString("versionId");

    //inherited
    public final StringPath vlanId = _super.vlanId;

    //inherited
    public final StringPath vlanSetTrunk = _super.vlanSetTrunk;

    public final EnumPath<LogicalInterface.VlanState> vlanState = createEnum("vlanState", LogicalInterface.VlanState.class);

    public final StringPath vrf = createString("vrf");

    public QLogicalInterface(String variable) {
        super(LogicalInterface.class, forVariable(variable));
    }

    public QLogicalInterface(Path<? extends LogicalInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLogicalInterface(PathMetadata metadata) {
        super(LogicalInterface.class, metadata);
    }

}

