package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeInterface is a Querydsl query type for NodeInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeInterface extends EntityPathBase<NodeInterface> {

    private static final long serialVersionUID = 1895862956L;

    public static final QNodeInterface nodeInterface = new QNodeInterface("nodeInterface");

    public final QAbstractInterface _super = new QAbstractInterface(this);

    public final StringPath acronym = createString("acronym");

    //inherited
    public final NumberPath<Float> actualDemandsMbps = _super.actualDemandsMbps;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus> adminStatus = createEnum("adminStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus.class);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType> authentication = _super.authentication;

    //inherited
    public final StringPath authenticationKey = _super.authenticationKey;

    public final StringPath capacity = createString("capacity");

    public final NumberPath<Integer> channel = createNumber("channel", Integer.class);

    public final NumberPath<Float> chromaticDispersion = createNumber("chromaticDispersion", Float.class);

    //inherited
    public final StringPath commandLine = _super.commandLine;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType> connector = createEnum("connector", com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType.class);

    //inherited
    public final EnumPath<CPOSChannelType> cposChannelType = _super.cposChannelType;

    //inherited
    public final StringPath CVlanId = _super.CVlanId;

    //inherited
    public final NumberPath<Integer> delay = _super.delay;

    //inherited
    public final StringPath description = _super.description;

    public final NumberPath<Float> dispersionTolerance = createNumber("dispersionTolerance", Float.class);

    public final NumberPath<Float> distance = createNumber("distance", Float.class);

    //inherited
    public final StringPath dumpsScript = _super.dumpsScript;

    public final StringPath dumpsSerialNumber = createString("dumpsSerialNumber");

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

    public final StringPath externalStateDescription = createString("externalStateDescription");

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    //inherited
    public final BooleanPath hasSubInterface = _super.hasSubInterface;

    //inherited
    public final StringPath id = _super.id;

    public final NumberPath<Integer> interfaceIndex = createNumber("interfaceIndex", Integer.class);

    public final StringPath interfaceName = createString("interfaceName");

    public final EnumPath<NodeInterfaceType> interfaceType = createEnum("interfaceType", NodeInterfaceType.class);

    //inherited
    public final StringPath ipData = _super.ipData;

    //inherited
    public final StringPath ipDataV6 = _super.ipDataV6;

    public final StringPath ipOspfCost = createString("ipOspfCost");

    //inherited
    public final StringPath keychainName = _super.keychainName;

    public final NumberPath<Integer> lambda = createNumber("lambda", Integer.class);

    public final StringPath lambdaName = createString("lambdaName");

    //inherited
    public final StringPath linkLocalAddress = _super.linkLocalAddress;

    public final NumberPath<Integer> logicalInterface = createNumber("logicalInterface", Integer.class);

    public final StringPath logicalPortName = createString("logicalPortName");

    public final NumberPath<Float> loss = createNumber("loss", Float.class);

    public final StringPath maxModulation = createString("maxModulation");

    public final NumberPath<Float> maxOpPwrOutput = createNumber("maxOpPwrOutput", Float.class);

    public final NumberPath<Float> maxOptRecSensibility = createNumber("maxOptRecSensibility", Float.class);

    public final NumberPath<Float> maxOutExtinction = createNumber("maxOutExtinction", Float.class);

    public final NumberPath<Float> maxPwrConsumption = createNumber("maxPwrConsumption", Float.class);

    public final NumberPath<Float> minOptPwrOutput = createNumber("minOptPwrOutput", Float.class);

    public final NumberPath<Float> minOptRecSensibility = createNumber("minOptRecSensibility", Float.class);

    public final NumberPath<Float> minOutExtinction = createNumber("minOutExtinction", Float.class);

    public final NumberPath<Float> minPwrConsumption = createNumber("minPwrConsumption", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode> mode = createEnum("mode", com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode.class);

    //inherited
    public final NumberPath<Integer> mplsl2vcId = _super.mplsl2vcId;

    //inherited
    public final StringPath mplsL2vcIp = _super.mplsL2vcIp;

    //inherited
    public final BooleanPath mplsTsvpTe = _super.mplsTsvpTe;

    public final StringPath nodeBoardId = createString("nodeBoardId");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeInterfaceStatus = createString("nodeInterfaceStatus");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = _super.nodeState;

    public final NumberPath<Float> osnrTolerance = createNumber("osnrTolerance", Float.class);

    public final StringPath partnumber = createString("partnumber");

    //inherited
    public final StringPath physicalAddress = _super.physicalAddress;

    public final EnumPath<AbstractInterface.RingInterfaceConfiguration> physicalInterface = createEnum("physicalInterface", AbstractInterface.RingInterfaceConfiguration.class);

    //inherited
    public final StringPath portChannelId = _super.portChannelId;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode> portChannelMode = createEnum("portChannelMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PortDirection> portDirection = createEnum("portDirection", com.nettom.ace.ucmdb.domain.model.UserTypes.PortDirection.class);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel> possibleLevel = _super.possibleLevel;

    //inherited
    public final StringPath realPortName = _super.realPortName;

    //inherited
    public final StringPath routeMap = _super.routeMap;

    public final StringPath serial = createString("serial");

    public final StringPath sfpDescription = createString("sfpDescription");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final StringPath stationName = createString("stationName");

    public final StringPath transceiverDesc = createString("transceiverDesc");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection> transmissionDirection = createEnum("transmissionDirection", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection.class);

    public final StringPath trLinkId = createString("trLinkId");

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final StringPath vlanId = _super.vlanId;

    //inherited
    public final StringPath vlanSetTrunk = _super.vlanSetTrunk;

    public QNodeInterface(String variable) {
        super(NodeInterface.class, forVariable(variable));
    }

    public QNodeInterface(Path<? extends NodeInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeInterface(PathMetadata metadata) {
        super(NodeInterface.class, metadata);
    }

}

