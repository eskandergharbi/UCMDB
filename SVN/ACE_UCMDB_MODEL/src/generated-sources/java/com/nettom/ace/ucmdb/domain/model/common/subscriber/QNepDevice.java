package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepDevice is a Querydsl query type for NepDevice
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepDevice extends EntityPathBase<NepDevice> {

    private static final long serialVersionUID = -204736411L;

    public static final QNepDevice nepDevice = new QNepDevice("nepDevice");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath activatedBy = createString("activatedBy");

    public final StringPath activationDate = createString("activationDate");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath changeReason = createString("changeReason");

    public final StringPath deviceType = createString("deviceType");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Long> fnWorkOrder = createNumber("fnWorkOrder", Long.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath installed = createString("installed");

    public final StringPath itemCode = createString("itemCode");

    public final StringPath locationId = createString("locationId");

    public final StringPath login = createString("login");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath port = createString("port");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath serviceInstanceId = createString("serviceInstanceId");

    public final StringPath status = createString("status");

    public final StringPath stbGuid = createString("stbGuid");

    public final StringPath stbSequence = createString("stbSequence");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subscriber = createString("subscriber");

    public final StringPath vendor = createString("vendor");

    public QNepDevice(String variable) {
        super(NepDevice.class, forVariable(variable));
    }

    public QNepDevice(Path<? extends NepDevice> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepDevice(PathMetadata metadata) {
        super(NepDevice.class, metadata);
    }

}

