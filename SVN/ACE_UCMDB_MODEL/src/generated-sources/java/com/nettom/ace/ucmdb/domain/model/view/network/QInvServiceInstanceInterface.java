package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvServiceInstanceInterface is a Querydsl query type for InvServiceInstanceInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvServiceInstanceInterface extends EntityPathBase<InvServiceInstanceInterface> {

    private static final long serialVersionUID = -1902744610L;

    public static final QInvServiceInstanceInterface invServiceInstanceInterface = new QInvServiceInstanceInterface("invServiceInstanceInterface");

    public final StringPath bridgeDomain = createString("bridgeDomain");

    public final NumberPath<Integer> encapsulation = createNumber("encapsulation", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType> serviceInstanceType = createEnum("serviceInstanceType", com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> state = createEnum("state", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    public final StringPath vid = createString("vid");

    public QInvServiceInstanceInterface(String variable) {
        super(InvServiceInstanceInterface.class, forVariable(variable));
    }

    public QInvServiceInstanceInterface(Path<? extends InvServiceInstanceInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvServiceInstanceInterface(PathMetadata metadata) {
        super(InvServiceInstanceInterface.class, metadata);
    }

}

