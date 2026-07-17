package com.nettom.ace.ucmdb.domain.model.network.mpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMplsDetails is a Querydsl query type for MplsDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMplsDetails extends EntityPathBase<MplsDetails> {

    private static final long serialVersionUID = 1893744667L;

    public static final QMplsDetails mplsDetails = new QMplsDetails("mplsDetails");

    public final com.nettom.ace.ucmdb.domain.model.QMplsWoObject _super = new com.nettom.ace.ucmdb.domain.model.QMplsWoObject(this);

    public final StringPath accessDeviceId = createString("accessDeviceId");

    public final StringPath accessDeviceName = createString("accessDeviceName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType> accessDeviceType = createEnum("accessDeviceType", com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> accessNodeType = createEnum("accessNodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath accessPortNo = createString("accessPortNo");

    public final StringPath accessPortType = createString("accessPortType");

    public final StringPath accessTerminated = createString("accessTerminated");

    public final DateTimePath<java.time.LocalDateTime> atpDate = createDateTime("atpDate", java.time.LocalDateTime.class);

    public final StringPath ceConfiguration = createString("ceConfiguration");

    public final StringPath ceEnable = createString("ceEnable");

    public final StringPath ceId = createString("ceId");

    public final NumberPath<Double> ceInterfaceSpeed = createNumber("ceInterfaceSpeed", Double.class);

    public final EnumPath<SpeedUnit> ceInterfaceSpeedUnit = createEnum("ceInterfaceSpeedUnit", SpeedUnit.class);

    public final StringPath ceLanIp = createString("ceLanIp");

    public final StringPath ceLoopBackIp = createString("ceLoopBackIp");

    public final StringPath ceNeName = createString("ceNeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> ceNeType = createEnum("ceNeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath cePhysicalLocation = createString("cePhysicalLocation");

    public final StringPath ceWanIp1 = createString("ceWanIp1");

    public final StringPath ceWanIp2 = createString("ceWanIp2");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final EnumPath<ConnectivityType> connectivityType = createEnum("connectivityType", ConnectivityType.class);

    public final StringPath contactEmail = createString("contactEmail");

    public final StringPath contactNo = createString("contactNo");

    public final StringPath contactPerson = createString("contactPerson");

    public final StringPath customer = createString("customer");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath hqFlag = createString("hqFlag");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath manageIp = createString("manageIp");

    public final StringPath managerNameNo = createString("managerNameNo");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath notes = createString("notes");

    public final StringPath outSourced = createString("outSourced");

    public final StringPath peConfiguration = createString("peConfiguration");

    public final StringPath peDeviceName = createString("peDeviceName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> peDeviceType = createEnum("peDeviceType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath peInterfaceDesc = createString("peInterfaceDesc");

    public final NumberPath<Integer> peInterfaceIndex = createNumber("peInterfaceIndex", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType> peInterfaceKind = createEnum("peInterfaceKind", com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType.class);

    public final StringPath peInterfaceParentName = createString("peInterfaceParentName");

    public final StringPath peIpAddress = createString("peIpAddress");

    public final StringPath peTerminatedDeviceId = createString("peTerminatedDeviceId");

    public final StringPath rdIdVpn = createString("rdIdVpn");

    //inherited
    public final StringPath requestId = _super.requestId;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType> routingProtocoltype = createEnum("routingProtocoltype", com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType.class);

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath serviceDeliveryWoNo = createString("serviceDeliveryWoNo");

    public final StringPath subContractorConnectivityType = createString("subContractorConnectivityType");

    //inherited
    public final StringPath submitter = _super.submitter;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subscriber = createString("subscriber");

    public final StringPath teamLeaderNameNo = createString("teamLeaderNameNo");

    public final StringPath technicianNameNo = createString("technicianNameNo");

    public final EnumPath<TopologyType> topologyType = createEnum("topologyType", TopologyType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.sla.SlaCategory> typeOfMaintenance = createEnum("typeOfMaintenance", com.nettom.ace.ucmdb.domain.model.common.sla.SlaCategory.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public final StringPath vrfName = createString("vrfName");

    //inherited
    public final StringPath woStatusDescription = _super.woStatusDescription;

    public QMplsDetails(String variable) {
        super(MplsDetails.class, forVariable(variable));
    }

    public QMplsDetails(Path<? extends MplsDetails> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMplsDetails(PathMetadata metadata) {
        super(MplsDetails.class, metadata);
    }

}

