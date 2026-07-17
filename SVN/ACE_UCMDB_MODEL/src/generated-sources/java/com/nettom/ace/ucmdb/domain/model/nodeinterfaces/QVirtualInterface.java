package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVirtualInterface is a Querydsl query type for VirtualInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVirtualInterface extends EntityPathBase<VirtualInterface> {

    private static final long serialVersionUID = -1396433671L;

    public static final QVirtualInterface virtualInterface = new QVirtualInterface("virtualInterface");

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

    //inherited
    public final StringPath physicalAddress = _super.physicalAddress;

    //inherited
    public final StringPath portChannelId = _super.portChannelId;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode> portChannelMode = _super.portChannelMode;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> possibleLevel = _super.possibleLevel;

    //inherited
    public final StringPath realPortName = _super.realPortName;

    //inherited
    public final StringPath routeMap = _super.routeMap;

    public final StringPath versionId = createString("versionId");

    //inherited
    public final StringPath vlanId = _super.vlanId;

    //inherited
    public final StringPath vlanSetTrunk = _super.vlanSetTrunk;

    public QVirtualInterface(String variable) {
        super(VirtualInterface.class, forVariable(variable));
    }

    public QVirtualInterface(Path<? extends VirtualInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVirtualInterface(PathMetadata metadata) {
        super(VirtualInterface.class, metadata);
    }

}

