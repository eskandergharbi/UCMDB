package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSubInterface is a Querydsl query type for InvSubInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSubInterface extends EntityPathBase<InvSubInterface> {

    private static final long serialVersionUID = 2039944175L;

    public static final QInvSubInterface invSubInterface = new QInvSubInterface("invSubInterface");

    public final StringPath adminStatus = createString("adminStatus");

    public final StringPath cVlanId = createString("cVlanId");

    public final StringPath description = createString("description");

    public final StringPath encapsulationType = createString("encapsulationType");

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath ipDataId = createString("ipDataId");

    public final StringPath linkLocal = createString("linkLocal");

    public final StringPath mask = createString("mask");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = createEnum("neType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeInterfaceId = createString("nodeInterfaceId");

    public final StringPath objectId = createString("objectId");

    public final StringPath physicalAddress = createString("physicalAddress");

    public final NumberPath<Float> prefix = createNumber("prefix", Float.class);

    public final NumberPath<Integer> subInterfaceIndex = createNumber("subInterfaceIndex", Integer.class);

    public final StringPath timeSlot = createString("timeSlot");

    public final StringPath v6IpAddress = createString("v6IpAddress");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public QInvSubInterface(String variable) {
        super(InvSubInterface.class, forVariable(variable));
    }

    public QInvSubInterface(Path<? extends InvSubInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSubInterface(PathMetadata metadata) {
        super(InvSubInterface.class, metadata);
    }

}

