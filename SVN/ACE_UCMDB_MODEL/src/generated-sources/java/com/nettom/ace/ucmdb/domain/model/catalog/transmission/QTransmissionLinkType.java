package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QTransmissionLinkType is a Querydsl query type for TransmissionLinkType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTransmissionLinkType extends EntityPathBase<TransmissionLinkType> {

    private static final long serialVersionUID = 460611334L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QTransmissionLinkType transmissionLinkType = new QTransmissionLinkType("transmissionLinkType");

    public final StringPath alias = createString("alias");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final StringPath catalogId = createString("catalogId");

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final NumberPath<Integer> endOfLife = createNumber("endOfLife", Integer.class);

    public final com.nettom.ace.ucmdb.domain.model.QEquipment equipment;

    public final BooleanPath ethToMLppp = createBoolean("ethToMLppp");

    public final BooleanPath hasAdmFunctionality = createBoolean("hasAdmFunctionality");

    public final StringPath id = createString("id");

    public final BooleanPath isChannelized = createBoolean("isChannelized");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType> linkType = createEnum("linkType", com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType.class);

    public final StringPath linkTypeModel = createString("linkTypeModel");

    public final StringPath manufacturer = createString("manufacturer");

    public final NumberPath<Long> maxE1Capacity = createNumber("maxE1Capacity", Long.class);

    public final StringPath name = createString("name");

    public final NumberPath<Long> nbLinkPieces = createNumber("nbLinkPieces", Long.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OduConnectionType> oduConnectionType = createEnum("oduConnectionType", com.nettom.ace.ucmdb.domain.model.UserTypes.OduConnectionType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OduType> oduType = createEnum("oduType", com.nettom.ace.ucmdb.domain.model.UserTypes.OduType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology> transmissionTechnology = createEnum("transmissionTechnology", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology.class);

    public final NumberPath<Float> upStreamCapacity = createNumber("upStreamCapacity", Float.class);

    public QTransmissionLinkType(String variable) {
        this(TransmissionLinkType.class, forVariable(variable), INITS);
    }

    public QTransmissionLinkType(Path<? extends TransmissionLinkType> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QTransmissionLinkType(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QTransmissionLinkType(PathMetadata metadata, PathInits inits) {
        this(TransmissionLinkType.class, metadata, inits);
    }

    public QTransmissionLinkType(Class<? extends TransmissionLinkType> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.equipment = inits.isInitialized("equipment") ? new com.nettom.ace.ucmdb.domain.model.QEquipment(forProperty("equipment"), inits.get("equipment")) : null;
    }

}

