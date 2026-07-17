package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QProvisionnedCircuit is a Querydsl query type for ProvisionnedCircuit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProvisionnedCircuit extends EntityPathBase<ProvisionnedCircuit> {

    private static final long serialVersionUID = -1667140246L;

    public static final QProvisionnedCircuit provisionnedCircuit = new QProvisionnedCircuit("provisionnedCircuit");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final DateTimePath<java.util.Date> circuitDate = createDateTime("circuitDate", java.util.Date.class);

    public final StringPath circuitTrafficId = createString("circuitTrafficId");

    public final StringPath description = createString("description");

    public final StringPath destinationId = createString("destinationId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath inInterface = createString("inInterface");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath inVc12 = createString("inVc12");

    public final StringPath inVc4 = createString("inVc4");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath outInterface = createString("outInterface");

    public final StringPath outVc12 = createString("outVc12");

    public final StringPath outVc4 = createString("outVc4");

    public final NumberPath<Float> provisionedCapacity = createNumber("provisionedCapacity", Float.class);

    public final NumberPath<Float> remainingCapacity = createNumber("remainingCapacity", Float.class);

    public final StringPath requester = createString("requester");

    public final StringPath sourceId = createString("sourceId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode> transmissionMode = createEnum("transmissionMode", com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode.class);

    public final StringPath type = createString("type");

    public final StringPath vendor = createString("vendor");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlan = createString("vlan");

    public QProvisionnedCircuit(String variable) {
        super(ProvisionnedCircuit.class, forVariable(variable));
    }

    public QProvisionnedCircuit(Path<? extends ProvisionnedCircuit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QProvisionnedCircuit(PathMetadata metadata) {
        super(ProvisionnedCircuit.class, metadata);
    }

}

