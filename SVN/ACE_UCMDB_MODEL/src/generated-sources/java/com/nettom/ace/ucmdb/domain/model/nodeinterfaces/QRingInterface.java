package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRingInterface is a Querydsl query type for RingInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRingInterface extends EntityPathBase<RingInterface> {

    private static final long serialVersionUID = -1234916802L;

    public static final QRingInterface ringInterface = new QRingInterface("ringInterface");

    public final QLogicalInterface _super = new QLogicalInterface(this);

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

    //inherited
    public final StringPath destination = _super.destination;

    //inherited
    public final BooleanPath deviceManagement = _super.deviceManagement;

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

    public final StringPath eastNeighborMacAddress = createString("eastNeighborMacAddress");

    public final NumberPath<Integer> eastRprFairnessA1BW = createNumber("eastRprFairnessA1BW", Integer.class);

    public final NumberPath<Integer> eastRprFairnessAllocBW = createNumber("eastRprFairnessAllocBW", Integer.class);

    public final NumberPath<Integer> eastRprFairnessReservedBW = createNumber("eastRprFairnessReservedBW", Integer.class);

    public final NumberPath<Integer> eastRprFairnessWeight = createNumber("eastRprFairnessWeight", Integer.class);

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

    //inherited
    public final StringPath interfaceId = _super.interfaceId;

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

    public final StringPath localMacAddress = createString("localMacAddress");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType> logicalInterfaceType = _super.logicalInterfaceType;

    //inherited
    public final StringPath metric = _super.metric;

    //inherited
    public final NumberPath<Integer> mplsl2vcId = _super.mplsl2vcId;

    //inherited
    public final StringPath mplsL2vcIp = _super.mplsL2vcIp;

    //inherited
    public final BooleanPath mplsTsvpTe = _super.mplsTsvpTe;

    //inherited
    public final StringPath nodeId = _super.nodeId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = _super.nodeState;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = _super.nodeType;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType> ospfType = _super.ospfType;

    //inherited
    public final StringPath path = _super.path;

    //inherited
    public final StringPath physicalAddress = _super.physicalAddress;

    //inherited
    public final StringPath policy = _super.policy;

    //inherited
    public final StringPath portChannelId = _super.portChannelId;

    //inherited
    public final StringPath portChannelIndex = _super.portChannelIndex;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode> portChannelMode = _super.portChannelMode;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> possibleLevel = _super.possibleLevel;

    //inherited
    public final StringPath protocol = _super.protocol;

    //inherited
    public final StringPath realPortName = _super.realPortName;

    //inherited
    public final StringPath routeMap = _super.routeMap;

    public final NumberPath<Integer> rprTotalBW = createNumber("rprTotalBW", Integer.class);

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final StringPath vlanId = _super.vlanId;

    //inherited
    public final StringPath vlanSetTrunk = _super.vlanSetTrunk;

    //inherited
    public final EnumPath<LogicalInterface.VlanState> vlanState = _super.vlanState;

    //inherited
    public final StringPath vrf = _super.vrf;

    public final StringPath westNeighborMacAddress = createString("westNeighborMacAddress");

    public final NumberPath<Integer> westRprFairnessA1BW = createNumber("westRprFairnessA1BW", Integer.class);

    public final NumberPath<Integer> westRprFairnessAllocBW = createNumber("westRprFairnessAllocBW", Integer.class);

    public final NumberPath<Integer> westRprFairnessReservedBW = createNumber("westRprFairnessReservedBW", Integer.class);

    public final NumberPath<Integer> westRprFairnessWeight = createNumber("westRprFairnessWeight", Integer.class);

    public QRingInterface(String variable) {
        super(RingInterface.class, forVariable(variable));
    }

    public QRingInterface(Path<? extends RingInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRingInterface(PathMetadata metadata) {
        super(RingInterface.class, metadata);
    }

}

