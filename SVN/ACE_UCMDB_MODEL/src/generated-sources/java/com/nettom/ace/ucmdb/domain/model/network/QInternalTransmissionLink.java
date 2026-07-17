package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QInternalTransmissionLink is a Querydsl query type for InternalTransmissionLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInternalTransmissionLink extends EntityPathBase<InternalTransmissionLink> {

    private static final long serialVersionUID = 739509058L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QInternalTransmissionLink internalTransmissionLink = new QInternalTransmissionLink("internalTransmissionLink");

    public final QTransmissionLink _super;

    //inherited
    public final NumberPath<Float> capacity;

    //inherited
    public final NumberPath<Float> congestionThreshold;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> connectionTypeHint;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection> direction;

    //inherited
    public final NumberPath<Long> duplication;

    //inherited
    public final NumberPath<Long> e1Capacity;

    //inherited
    public final BooleanPath enabledRlag;

    //inherited
    public final BooleanPath ethToMLppp;

    //inherited
    public final NumberPath<Float> frequency;

    //inherited
    public final StringPath id;

    //inherited
    public final StringPath instanceType;

    //inherited
    public final BooleanPath isAutoCreated;

    //inherited
    public final BooleanPath isMaintenanceMode;

    //inherited
    public final EnumPath<TransmissionLink.LastModifiedModule> lastModifiedIn;

    //inherited
    public final StringPath levelxlink;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> linkDate;

    //inherited
    public final StringPath linkName;

    //inherited
    public final StringPath name;

    //inherited
    public final NumberPath<Long> nbPcmChanUnused;

    //inherited
    public final NumberPath<Long> nbPcmLink;

    //inherited
    public final NumberPath<Long> nbPcmLinkUnused;

    //inherited
    public final StringPath node1Id;

    //inherited
    public final StringPath node1Type;

    //inherited
    public final StringPath node2Id;

    //inherited
    public final StringPath node2Type;

    //inherited
    public final StringPath nodeInterface1Id;

    //inherited
    public final StringPath nodeInterface2Id;

    //inherited
    public final StringPath objectId;

    //inherited
    public final EnumPath<TransmissionLink.ParentProcess> parentProcess;

    // inherited
    public final com.nettom.ace.ucmdb.domain.model.QPathMw pathMw;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> provisionedDate;

    //inherited
    public final StringPath requester;

    //inherited
    public final NumberPath<Float> routingMetric;

    //inherited
    public final NumberPath<Integer> sourceIndex;

    //inherited
    public final StringPath type;

    //inherited
    public final StringPath vcCfgDescription;

    public QInternalTransmissionLink(String variable) {
        this(InternalTransmissionLink.class, forVariable(variable), INITS);
    }

    public QInternalTransmissionLink(Path<? extends InternalTransmissionLink> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QInternalTransmissionLink(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QInternalTransmissionLink(PathMetadata metadata, PathInits inits) {
        this(InternalTransmissionLink.class, metadata, inits);
    }

    public QInternalTransmissionLink(Class<? extends InternalTransmissionLink> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new QTransmissionLink(type, metadata, inits);
        this.capacity = _super.capacity;
        this.congestionThreshold = _super.congestionThreshold;
        this.connectionTypeHint = _super.connectionTypeHint;
        this.direction = _super.direction;
        this.duplication = _super.duplication;
        this.e1Capacity = _super.e1Capacity;
        this.enabledRlag = _super.enabledRlag;
        this.ethToMLppp = _super.ethToMLppp;
        this.frequency = _super.frequency;
        this.id = _super.id;
        this.instanceType = _super.instanceType;
        this.isAutoCreated = _super.isAutoCreated;
        this.isMaintenanceMode = _super.isMaintenanceMode;
        this.lastModifiedIn = _super.lastModifiedIn;
        this.levelxlink = _super.levelxlink;
        this.linkDate = _super.linkDate;
        this.linkName = _super.linkName;
        this.name = _super.name;
        this.nbPcmChanUnused = _super.nbPcmChanUnused;
        this.nbPcmLink = _super.nbPcmLink;
        this.nbPcmLinkUnused = _super.nbPcmLinkUnused;
        this.node1Id = _super.node1Id;
        this.node1Type = _super.node1Type;
        this.node2Id = _super.node2Id;
        this.node2Type = _super.node2Type;
        this.nodeInterface1Id = _super.nodeInterface1Id;
        this.nodeInterface2Id = _super.nodeInterface2Id;
        this.objectId = _super.objectId;
        this.parentProcess = _super.parentProcess;
        this.pathMw = _super.pathMw;
        this.provisionedDate = _super.provisionedDate;
        this.requester = _super.requester;
        this.routingMetric = _super.routingMetric;
        this.sourceIndex = _super.sourceIndex;
        this.type = _super.type;
        this.vcCfgDescription = _super.vcCfgDescription;
    }

}

