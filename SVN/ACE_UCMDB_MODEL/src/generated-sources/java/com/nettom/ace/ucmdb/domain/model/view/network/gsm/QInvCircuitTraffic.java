package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCircuitTraffic is a Querydsl query type for InvCircuitTraffic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCircuitTraffic extends EntityPathBase<InvCircuitTraffic> {

    private static final long serialVersionUID = 323315670L;

    public static final QInvCircuitTraffic invCircuitTraffic = new QInvCircuitTraffic("invCircuitTraffic");

    public final StringPath additionalInfo = createString("additionalInfo");

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath circuitTypeId = createString("circuitTypeId");

    public final StringPath circuitTypeName = createString("circuitTypeName");

    public final StringPath description = createString("description");

    public final StringPath destinationNodeName = createString("destinationNodeName");

    public final StringPath id = createString("id");

    public final StringPath inInterfaceName = createString("inInterfaceName");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath inTribDetail = createString("inTribDetail");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath outInterfaceName = createString("outInterfaceName");

    public final StringPath outTribDetail = createString("outTribDetail");

    public final StringPath protectedId = createString("protectedId");

    public final StringPath requester = createString("requester");

    public final StringPath sourceNameName = createString("sourceNameName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final StringPath versionId = createString("versionId");

    public final StringPath vlan = createString("vlan");

    public QInvCircuitTraffic(String variable) {
        super(InvCircuitTraffic.class, forVariable(variable));
    }

    public QInvCircuitTraffic(Path<? extends InvCircuitTraffic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCircuitTraffic(PathMetadata metadata) {
        super(InvCircuitTraffic.class, metadata);
    }

}

