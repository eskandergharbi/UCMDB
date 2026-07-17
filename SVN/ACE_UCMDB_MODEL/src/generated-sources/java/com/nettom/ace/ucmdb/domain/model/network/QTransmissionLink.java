package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QTransmissionLink is a Querydsl query type for TransmissionLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTransmissionLink extends EntityPathBase<TransmissionLink> {

    private static final long serialVersionUID = -2054198939L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QTransmissionLink transmissionLink = new QTransmissionLink("transmissionLink");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> connectionTypeHint = createEnum("connectionTypeHint", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection> direction = createEnum("direction", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection.class);

    public final NumberPath<Long> duplication = createNumber("duplication", Long.class);

    public final NumberPath<Long> e1Capacity = createNumber("e1Capacity", Long.class);

    public final BooleanPath enabledRlag = createBoolean("enabledRlag");

    public final BooleanPath ethToMLppp = createBoolean("ethToMLppp");

    public final NumberPath<Float> frequency = createNumber("frequency", Float.class);

    public final StringPath id = createString("id");

    public final StringPath instanceType = createString("instanceType");

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isMaintenanceMode = createBoolean("isMaintenanceMode");

    public final EnumPath<TransmissionLink.LastModifiedModule> lastModifiedIn = createEnum("lastModifiedIn", TransmissionLink.LastModifiedModule.class);

    public final StringPath levelxlink = createString("levelxlink");

    public final DateTimePath<java.time.LocalDateTime> linkDate = createDateTime("linkDate", java.time.LocalDateTime.class);

    public final StringPath linkName = createString("linkName");

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbPcmChanUnused = createNumber("nbPcmChanUnused", Long.class);

    public final NumberPath<Long> nbPcmLink = createNumber("nbPcmLink", Long.class);

    public final NumberPath<Long> nbPcmLinkUnused = createNumber("nbPcmLinkUnused", Long.class);

    public final StringPath node1Id = createString("node1Id");

    public final StringPath node1Type = createString("node1Type");

    public final StringPath node2Id = createString("node2Id");

    public final StringPath node2Type = createString("node2Type");

    public final StringPath nodeInterface1Id = createString("nodeInterface1Id");

    public final StringPath nodeInterface2Id = createString("nodeInterface2Id");

    public final StringPath objectId = createString("objectId");

    public final EnumPath<TransmissionLink.ParentProcess> parentProcess = createEnum("parentProcess", TransmissionLink.ParentProcess.class);

    public final com.nettom.ace.ucmdb.domain.model.QPathMw pathMw;

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath requester = createString("requester");

    public final NumberPath<Float> routingMetric = createNumber("routingMetric", Float.class);

    public final NumberPath<Integer> sourceIndex = createNumber("sourceIndex", Integer.class);

    public final StringPath type = createString("type");

    public final StringPath vcCfgDescription = createString("vcCfgDescription");

    public QTransmissionLink(String variable) {
        this(TransmissionLink.class, forVariable(variable), INITS);
    }

    public QTransmissionLink(Path<? extends TransmissionLink> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QTransmissionLink(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QTransmissionLink(PathMetadata metadata, PathInits inits) {
        this(TransmissionLink.class, metadata, inits);
    }

    public QTransmissionLink(Class<? extends TransmissionLink> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.pathMw = inits.isInitialized("pathMw") ? new com.nettom.ace.ucmdb.domain.model.QPathMw(forProperty("pathMw"), inits.get("pathMw")) : null;
    }

}

