package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNodeInterface is a Querydsl query type for InvNodeInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNodeInterface extends EntityPathBase<InvNodeInterface> {

    private static final long serialVersionUID = 1838190615L;

    public static final QInvNodeInterface invNodeInterface = new QInvNodeInterface("invNodeInterface");

    public final StringPath adminStatus = createString("adminStatus");

    public final StringPath assetType = createString("assetType");

    public final StringPath boardId = createString("boardId");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final NumberPath<Integer> cabinetIndex = createNumber("cabinetIndex", Integer.class);

    public final StringPath caption = createString("caption");

    public final StringPath cVlanId = createString("cVlanId");

    public final StringPath dumpsSerialNumber = createString("dumpsSerialNumber");

    public final StringPath externalState = createString("externalState");

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Integer> interfaceIndex = createNumber("interfaceIndex", Integer.class);

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath interfaceStatus = createString("interfaceStatus");

    public final StringPath interfaceType = createString("interfaceType");

    public final StringPath ipDataId = createString("ipDataId");

    public final NumberPath<Long> issueNumber = createNumber("issueNumber", Long.class);

    public final StringPath lambdaName = createString("lambdaName");

    public final StringPath mac = createString("mac");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> modelIdentifier = createEnum("modelIdentifier", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeInterfaceId = createString("nodeInterfaceId");

    public final StringPath nodeInterfaceStatusId = createString("nodeInterfaceStatusId");

    public final StringPath nodeName = createString("nodeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> nodeState = createEnum("nodeState", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface.RingInterfaceConfiguration> physicalInterface = createEnum("physicalInterface", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface.RingInterfaceConfiguration.class);

    public final StringPath portCaption = createString("portCaption");

    public final NumberPath<Long> possibleLevel = createNumber("possibleLevel", Long.class);

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath sfpDescription = createString("sfpDescription");

    public final NumberPath<Integer> shelfIndex = createNumber("shelfIndex", Integer.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final NumberPath<Integer> slotIndex = createNumber("slotIndex", Integer.class);

    public final StringPath stationName = createString("stationName");

    public final StringPath technology = createString("technology");

    public final StringPath trLinkId = createString("trLinkId");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public final StringPath vLanSetTrunk = createString("vLanSetTrunk");

    public final StringPath zoneName = createString("zoneName");

    public QInvNodeInterface(String variable) {
        super(InvNodeInterface.class, forVariable(variable));
    }

    public QInvNodeInterface(Path<? extends InvNodeInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNodeInterface(PathMetadata metadata) {
        super(InvNodeInterface.class, metadata);
    }

}

