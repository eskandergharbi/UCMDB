package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceInstanceInterface is a Querydsl query type for ServiceInstanceInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceInstanceInterface extends EntityPathBase<ServiceInstanceInterface> {

    private static final long serialVersionUID = 694264186L;

    public static final QServiceInstanceInterface serviceInstanceInterface = new QServiceInstanceInterface("serviceInstanceInterface");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath bridgeDomain = createString("bridgeDomain");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.Encapsulation> encapsulation = createEnum("encapsulation", com.nettom.ace.ucmdb.domain.model.UserTypes.Encapsulation.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeInterfaceId = createString("nodeInterfaceId");

    public final StringPath rewrite = createString("rewrite");

    public final NumberPath<Integer> serviceInstanceId = createNumber("serviceInstanceId", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType> serviceInstanceType = createEnum("serviceInstanceType", com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> state = createEnum("state", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath vid = createString("vid");

    public QServiceInstanceInterface(String variable) {
        super(ServiceInstanceInterface.class, forVariable(variable));
    }

    public QServiceInstanceInterface(Path<? extends ServiceInstanceInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceInstanceInterface(PathMetadata metadata) {
        super(ServiceInstanceInterface.class, metadata);
    }

}

