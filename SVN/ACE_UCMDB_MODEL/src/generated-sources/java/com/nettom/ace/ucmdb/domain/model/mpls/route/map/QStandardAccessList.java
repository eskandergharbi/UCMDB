package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QStandardAccessList is a Querydsl query type for StandardAccessList
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QStandardAccessList extends EntityPathBase<StandardAccessList> {

    private static final long serialVersionUID = -451648173L;

    public static final QStandardAccessList standardAccessList = new QStandardAccessList("standardAccessList");

    public final QAccessList _super = new QAccessList(this);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = _super.action;

    //inherited
    public final BooleanPath any = _super.any;

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath identifier = _super.identifier;

    //inherited
    public final StringPath nodeId = _super.nodeId;

    //inherited
    public final NumberPath<Integer> sequence = _super.sequence;

    //inherited
    public final StringPath srcIp = _super.srcIp;

    //inherited
    public final StringPath srcMask = _super.srcMask;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = _super.status;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QStandardAccessList(String variable) {
        super(StandardAccessList.class, forVariable(variable));
    }

    public QStandardAccessList(Path<? extends StandardAccessList> path) {
        super(path.getType(), path.getMetadata());
    }

    public QStandardAccessList(PathMetadata metadata) {
        super(StandardAccessList.class, metadata);
    }

}

