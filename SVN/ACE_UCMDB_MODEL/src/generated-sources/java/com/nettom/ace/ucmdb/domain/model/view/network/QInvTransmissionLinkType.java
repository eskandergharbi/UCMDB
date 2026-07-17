package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTransmissionLinkType is a Querydsl query type for InvTransmissionLinkType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTransmissionLinkType extends EntityPathBase<InvTransmissionLinkType> {

    private static final long serialVersionUID = 1980529095L;

    public static final QInvTransmissionLinkType invTransmissionLinkType = new QInvTransmissionLinkType("invTransmissionLinkType");

    public final StringPath alias = createString("alias");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final NumberPath<Float> congestionThreshold = createNumber("congestionThreshold", Float.class);

    public final StringPath dtype = createString("dtype");

    public final BooleanPath ethToMLppp = createBoolean("ethToMLppp");

    public final StringPath family = createString("family");

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType> linkType = createEnum("linkType", com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType.class);

    public final StringPath manufacturerId = createString("manufacturerId");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxE1Capacity = createNumber("maxE1Capacity", Long.class);

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology> transmissionTechnology = createEnum("transmissionTechnology", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology.class);

    public QInvTransmissionLinkType(String variable) {
        super(InvTransmissionLinkType.class, forVariable(variable));
    }

    public QInvTransmissionLinkType(Path<? extends InvTransmissionLinkType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTransmissionLinkType(PathMetadata metadata) {
        super(InvTransmissionLinkType.class, metadata);
    }

}

