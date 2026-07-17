package com.nettom.ace.ucmdb.domain.model.view.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvLogicalInterface is a Querydsl query type for InvLogicalInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvLogicalInterface extends EntityPathBase<InvLogicalInterface> {

    private static final long serialVersionUID = 135041658L;

    public static final QInvLogicalInterface invLogicalInterface = new QInvLogicalInterface("invLogicalInterface");

    public final NumberPath<Float> actualDemandsMbps = createNumber("actualDemandsMbps", Float.class);

    public final StringPath adminStatus = createString("adminStatus");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath cabinetIndex = createString("cabinetIndex");

    public final StringPath caption = createString("caption");

    public final StringPath cvlanId = createString("cvlanId");

    public final StringPath description = createString("description");

    public final StringPath destination = createString("destination");

    public final StringPath dType = createString("dType");

    public final StringPath eastNeighborMacAddress = createString("eastNeighborMacAddress");

    public final NumberPath<Integer> eastRprFairnessA1BW = createNumber("eastRprFairnessA1BW", Integer.class);

    public final NumberPath<Integer> eastRprFairnessAllocBW = createNumber("eastRprFairnessAllocBW", Integer.class);

    public final NumberPath<Integer> eastRprFairnessReservedBW = createNumber("eastRprFairnessReservedBW", Integer.class);

    public final NumberPath<Integer> eastRprFairnessWeight = createNumber("eastRprFairnessWeight", Integer.class);

    public final StringPath gateway = createString("gateway");

    public final StringPath gatewayV6 = createString("gatewayV6");

    public final StringPath id = createString("id");

    public final StringPath interfaceId = createString("interfaceId");

    public final StringPath interfaceIndex = createString("interfaceIndex");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath interfaceType = createString("interfaceType");

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath ipAddressV6 = createString("ipAddressV6");

    public final StringPath ipDataId = createString("ipDataId");

    public final StringPath ipDataV6Id = createString("ipDataV6Id");

    public final BooleanPath isDeviceManagement = createBoolean("isDeviceManagement");

    public final StringPath linkLocalAddress = createString("linkLocalAddress");

    public final StringPath localMacAddress = createString("localMacAddress");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType> logicalInterfaceType = createEnum("logicalInterfaceType", com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType.class);

    public final StringPath mask = createString("mask");

    public final StringPath metric = createString("metric");

    public final StringPath modelIdentifier = createString("modelIdentifier");

    public final StringPath nodeBoardId = createString("nodeBoardId");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeObjectId = createString("nodeObjectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = createEnum("nodeState", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    public final StringPath nodeType = createString("nodeType");

    public final StringPath path = createString("path");

    public final StringPath physicalAddress = createString("physicalAddress");

    public final StringPath portCaption = createString("portCaption");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode> portChannelMode = createEnum("portChannelMode", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode.class);

    public final NumberPath<Float> prefix = createNumber("prefix", Float.class);

    public final StringPath protocol = createString("protocol");

    public final StringPath realPortName = createString("realPortName");

    public final StringPath routeDomain = createString("routeDomain");

    public final NumberPath<Integer> rprTotalBW = createNumber("rprTotalBW", Integer.class);

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath sfpDescription = createString("sfpDescription");

    public final StringPath shelfIndex = createString("shelfIndex");

    public final StringPath siteId = createString("siteId");

    public final StringPath slotIndex = createString("slotIndex");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public final StringPath vlanSetTrunk = createString("vlanSetTrunk");

    public final StringPath vrf = createString("vrf");

    public final StringPath westNeighborMacAddress = createString("westNeighborMacAddress");

    public final NumberPath<Integer> westRprFairnessA1BW = createNumber("westRprFairnessA1BW", Integer.class);

    public final NumberPath<Integer> westRprFairnessAllocBW = createNumber("westRprFairnessAllocBW", Integer.class);

    public final NumberPath<Integer> westRprFairnessReservedBW = createNumber("westRprFairnessReservedBW", Integer.class);

    public final NumberPath<Integer> westRprFairnessWeight = createNumber("westRprFairnessWeight", Integer.class);

    public final StringPath zoneName = createString("zoneName");

    public QInvLogicalInterface(String variable) {
        super(InvLogicalInterface.class, forVariable(variable));
    }

    public QInvLogicalInterface(Path<? extends InvLogicalInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvLogicalInterface(PathMetadata metadata) {
        super(InvLogicalInterface.class, metadata);
    }

}

