package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTransmissionLink is a Querydsl query type for InvTransmissionLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTransmissionLink extends EntityPathBase<InvTransmissionLink> {

    private static final long serialVersionUID = 2035463405L;

    public static final QInvTransmissionLink invTransmissionLink = new QInvTransmissionLink("invTransmissionLink");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath board1Caption = createString("board1Caption");

    public final StringPath board1FarEndId = createString("board1FarEndId");

    public final StringPath board1Id = createString("board1Id");

    public final StringPath board1Index = createString("board1Index");

    public final StringPath board1TerminalId = createString("board1TerminalId");

    public final StringPath board1Type = createString("board1Type");

    public final StringPath board2Caption = createString("board2Caption");

    public final StringPath board2FarEndId = createString("board2FarEndId");

    public final StringPath board2Id = createString("board2Id");

    public final StringPath board2Index = createString("board2Index");

    public final StringPath board2TerminalId = createString("board2TerminalId");

    public final StringPath board2Type = createString("board2Type");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> connectionTypeHint = createEnum("connectionTypeHint", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection> direction = createEnum("direction", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection.class);

    public final StringPath dtype = createString("dtype");

    public final NumberPath<Long> duplication = createNumber("duplication", Long.class);

    public final NumberPath<Long> e1Capacity = createNumber("e1Capacity", Long.class);

    public final BooleanPath enabledRlag = createBoolean("enabledRlag");

    public final BooleanPath ethToMLppp = createBoolean("ethToMLppp");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath fromSite = createString("fromSite");

    public final StringPath fromSiteId = createString("fromSiteId");

    public final NumberPath<Double> fromSiteLat = createNumber("fromSiteLat", Double.class);

    public final NumberPath<Double> fromSiteLong = createNumber("fromSiteLong", Double.class);

    public final StringPath fromSiteName = createString("fromSiteName");

    public final StringPath fromZone = createString("fromZone");

    public final StringPath hubSite1 = createString("hubSite1");

    public final StringPath hubSite2 = createString("hubSite2");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath instanceType = createString("instanceType");

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isMaintenanceMode = createBoolean("isMaintenanceMode");

    public final BooleanPath isProtection = createBoolean("isProtection");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.LastModifiedModule> lastModifiedIn = createEnum("lastModifiedIn", com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.LastModifiedModule.class);

    public final StringPath levelxlink = createString("levelxlink");

    public final DateTimePath<java.time.LocalDateTime> linkDate = createDateTime("linkDate", java.time.LocalDateTime.class);

    public final StringPath linkName = createString("linkName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType> linkType = createEnum("linkType", com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType.class);

    public final StringPath logicalPortName1 = createString("logicalPortName1");

    public final StringPath logicalPortName2 = createString("logicalPortName2");

    public final StringPath manufacturer = createString("manufacturer");

    public final NumberPath<Long> maxE1Capacity = createNumber("maxE1Capacity", Long.class);

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbPcmChanUnused = createNumber("nbPcmChanUnused", Long.class);

    public final NumberPath<Long> nbPcmLink = createNumber("nbPcmLink", Long.class);

    public final NumberPath<Long> nbPcmLinkUnused = createNumber("nbPcmLinkUnused", Long.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath node1 = createString("node1");

    public final StringPath node1Id = createString("node1Id");

    public final StringPath node1manufacturer = createString("node1manufacturer");

    public final StringPath node1Model = createString("node1Model");

    public final StringPath node1Name = createString("node1Name");

    public final StringPath node1Type = createString("node1Type");

    public final StringPath node2 = createString("node2");

    public final StringPath node2Id = createString("node2Id");

    public final StringPath node2manufacturer = createString("node2manufacturer");

    public final StringPath node2Model = createString("node2Model");

    public final StringPath node2Name = createString("node2Name");

    public final StringPath node2Type = createString("node2Type");

    public final StringPath nodeInterface1Id = createString("nodeInterface1Id");

    public final StringPath nodeInterface1Name = createString("nodeInterface1Name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> nodeInterface1Type = createEnum("nodeInterface1Type", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath nodeInterface2Id = createString("nodeInterface2Id");

    public final StringPath nodeInterface2Name = createString("nodeInterface2Name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> nodeInterface2Type = createEnum("nodeInterface2Type", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath objectId = createString("objectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.ParentProcess> parentProcess = createEnum("parentProcess", com.nettom.ace.ucmdb.domain.model.network.TransmissionLink.ParentProcess.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath requester = createString("requester");

    public final NumberPath<Float> routingMetric = createNumber("routingMetric", Float.class);

    public final StringPath shelfType1 = createString("shelfType1");

    public final StringPath shelfType2 = createString("shelfType2");

    public final NumberPath<Integer> sourceIndex = createNumber("sourceIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology> technologie = createEnum("technologie", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology.class);

    public final StringPath toSite = createString("toSite");

    public final StringPath toSiteId = createString("toSiteId");

    public final NumberPath<Double> toSiteLat = createNumber("toSiteLat", Double.class);

    public final NumberPath<Double> toSiteLong = createNumber("toSiteLong", Double.class);

    public final StringPath toSiteName = createString("toSiteName");

    public final StringPath toZone = createString("toZone");

    public final StringPath type = createString("type");

    public final StringPath typeDtype = createString("typeDtype");

    public final StringPath typeName = createString("typeName");

    public final StringPath vcCfgDescription = createString("vcCfgDescription");

    public final StringPath versionId = createString("versionId");

    public QInvTransmissionLink(String variable) {
        super(InvTransmissionLink.class, forVariable(variable));
    }

    public QInvTransmissionLink(Path<? extends InvTransmissionLink> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTransmissionLink(PathMetadata metadata) {
        super(InvTransmissionLink.class, metadata);
    }

}

