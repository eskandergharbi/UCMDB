package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpExtendedAccessList is a Querydsl query type for IpExtendedAccessList
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpExtendedAccessList extends EntityPathBase<IpExtendedAccessList> {

    private static final long serialVersionUID = 1045094742L;

    public static final QIpExtendedAccessList ipExtendedAccessList = new QIpExtendedAccessList("ipExtendedAccessList");

    public final QExtendedAccessList _super = new QExtendedAccessList(this);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = _super.action;

    //inherited
    public final BooleanPath any = _super.any;

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final BooleanPath destAny = _super.destAny;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool> destCompareTool = _super.destCompareTool;

    //inherited
    public final StringPath destIp = _super.destIp;

    //inherited
    public final StringPath destMask = _super.destMask;

    //inherited
    public final StringPath destPort = _super.destPort;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath identifier = _super.identifier;

    //inherited
    public final StringPath log = _super.log;

    //inherited
    public final StringPath nodeId = _super.nodeId;

    //inherited
    public final StringPath options = _super.options;

    //inherited
    public final StringPath protocol = _super.protocol;

    //inherited
    public final NumberPath<Integer> sequence = _super.sequence;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool> srcCompareTool = _super.srcCompareTool;

    //inherited
    public final StringPath srcIp = _super.srcIp;

    //inherited
    public final StringPath srcMask = _super.srcMask;

    //inherited
    public final StringPath srcPort = _super.srcPort;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = _super.status;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QIpExtendedAccessList(String variable) {
        super(IpExtendedAccessList.class, forVariable(variable));
    }

    public QIpExtendedAccessList(Path<? extends IpExtendedAccessList> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpExtendedAccessList(PathMetadata metadata) {
        super(IpExtendedAccessList.class, metadata);
    }

}

