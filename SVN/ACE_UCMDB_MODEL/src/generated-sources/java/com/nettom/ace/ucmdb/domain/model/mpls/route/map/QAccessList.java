package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAccessList is a Querydsl query type for AccessList
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAccessList extends EntityPathBase<AccessList> {

    private static final long serialVersionUID = 34129590L;

    public static final QAccessList accessList = new QAccessList("accessList");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = createEnum("action", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction.class);

    public final BooleanPath any = createBoolean("any");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    public final StringPath srcIp = createString("srcIp");

    public final StringPath srcMask = createString("srcMask");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public QAccessList(String variable) {
        super(AccessList.class, forVariable(variable));
    }

    public QAccessList(Path<? extends AccessList> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAccessList(PathMetadata metadata) {
        super(AccessList.class, metadata);
    }

}

