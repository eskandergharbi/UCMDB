package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QExtendedAccessList is a Querydsl query type for ExtendedAccessList
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QExtendedAccessList extends EntityPathBase<ExtendedAccessList> {

    private static final long serialVersionUID = 923519183L;

    public static final QExtendedAccessList extendedAccessList = new QExtendedAccessList("extendedAccessList");

    public final QAccessList _super = new QAccessList(this);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = _super.action;

    //inherited
    public final BooleanPath any = _super.any;

    //inherited
    public final StringPath description = _super.description;

    public final BooleanPath destAny = createBoolean("destAny");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool> destCompareTool = createEnum("destCompareTool", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool.class);

    public final StringPath destIp = createString("destIp");

    public final StringPath destMask = createString("destMask");

    public final StringPath destPort = createString("destPort");

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath identifier = _super.identifier;

    public final StringPath log = createString("log");

    //inherited
    public final StringPath nodeId = _super.nodeId;

    public final StringPath options = createString("options");

    public final StringPath protocol = createString("protocol");

    //inherited
    public final NumberPath<Integer> sequence = _super.sequence;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool> srcCompareTool = createEnum("srcCompareTool", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool.class);

    //inherited
    public final StringPath srcIp = _super.srcIp;

    //inherited
    public final StringPath srcMask = _super.srcMask;

    public final StringPath srcPort = createString("srcPort");

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = _super.status;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QExtendedAccessList(String variable) {
        super(ExtendedAccessList.class, forVariable(variable));
    }

    public QExtendedAccessList(Path<? extends ExtendedAccessList> path) {
        super(path.getType(), path.getMetadata());
    }

    public QExtendedAccessList(PathMetadata metadata) {
        super(ExtendedAccessList.class, metadata);
    }

}

