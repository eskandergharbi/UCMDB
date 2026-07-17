package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceTypeHardware is a Querydsl query type for ServiceTypeHardware
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceTypeHardware extends EntityPathBase<ServiceTypeHardware> {

    private static final long serialVersionUID = 1041057181L;

    public static final QServiceTypeHardware serviceTypeHardware = new QServiceTypeHardware("serviceTypeHardware");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology> mediumType = createEnum("mediumType", com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath serviceTypeId = createString("serviceTypeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QServiceTypeHardware(String variable) {
        super(ServiceTypeHardware.class, forVariable(variable));
    }

    public QServiceTypeHardware(Path<? extends ServiceTypeHardware> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceTypeHardware(PathMetadata metadata) {
        super(ServiceTypeHardware.class, metadata);
    }

}

