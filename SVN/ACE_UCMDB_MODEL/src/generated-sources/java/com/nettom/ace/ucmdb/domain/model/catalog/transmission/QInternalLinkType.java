package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QInternalLinkType is a Querydsl query type for InternalLinkType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInternalLinkType extends EntityPathBase<InternalLinkType> {

    private static final long serialVersionUID = 1556939231L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QInternalLinkType internalLinkType = new QInternalLinkType("internalLinkType");

    public final QTransmissionLinkType _super;

    //inherited
    public final StringPath alias;

    //inherited
    public final NumberPath<Float> capacity;

    //inherited
    public final StringPath catalogId;

    //inherited
    public final NumberPath<Float> congestionThreshold;

    public final NumberPath<Integer> endOfLife = createNumber("endOfLife", Integer.class);

    // inherited
    public final com.nettom.ace.ucmdb.domain.model.QEquipment equipment;

    //inherited
    public final BooleanPath ethToMLppp;

    //inherited
    public final BooleanPath hasAdmFunctionality;

    //inherited
    public final StringPath id;

    //inherited
    public final BooleanPath isChannelized;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType> linkType;

    //inherited
    public final StringPath linkTypeModel;

    //inherited
    public final StringPath manufacturer;

    //inherited
    public final NumberPath<Long> maxE1Capacity;

    //inherited
    public final StringPath name;

    //inherited
    public final NumberPath<Long> nbLinkPieces;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OduConnectionType> oduConnectionType;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OduType> oduType;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology> transmissionTechnology;

    //inherited
    public final NumberPath<Float> upStreamCapacity;

    public QInternalLinkType(String variable) {
        this(InternalLinkType.class, forVariable(variable), INITS);
    }

    public QInternalLinkType(Path<? extends InternalLinkType> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QInternalLinkType(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QInternalLinkType(PathMetadata metadata, PathInits inits) {
        this(InternalLinkType.class, metadata, inits);
    }

    public QInternalLinkType(Class<? extends InternalLinkType> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this._super = new QTransmissionLinkType(type, metadata, inits);
        this.alias = _super.alias;
        this.capacity = _super.capacity;
        this.catalogId = _super.catalogId;
        this.congestionThreshold = _super.congestionThreshold;
        this.equipment = _super.equipment;
        this.ethToMLppp = _super.ethToMLppp;
        this.hasAdmFunctionality = _super.hasAdmFunctionality;
        this.id = _super.id;
        this.isChannelized = _super.isChannelized;
        this.linkType = _super.linkType;
        this.linkTypeModel = _super.linkTypeModel;
        this.manufacturer = _super.manufacturer;
        this.maxE1Capacity = _super.maxE1Capacity;
        this.name = _super.name;
        this.nbLinkPieces = _super.nbLinkPieces;
        this.oduConnectionType = _super.oduConnectionType;
        this.oduType = _super.oduType;
        this.transmissionMode = _super.transmissionMode;
        this.transmissionTechnology = _super.transmissionTechnology;
        this.upStreamCapacity = _super.upStreamCapacity;
    }

}

