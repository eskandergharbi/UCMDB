package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpPrefixList is a Querydsl query type for IpPrefixList
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpPrefixList extends EntityPathBase<IpPrefixList> {

    private static final long serialVersionUID = -1436611477L;

    public static final QIpPrefixList ipPrefixList = new QIpPrefixList("ipPrefixList");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = createEnum("action", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction.class);

    public final NumberPath<Integer> cidr1 = createNumber("cidr1", Integer.class);

    public final NumberPath<Integer> cidr2 = createNumber("cidr2", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool> comparisonTool = createEnum("comparisonTool", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool.class);

    public final StringPath desciption = createString("desciption");

    public final StringPath id = createString("id");

    public final StringPath mask = createString("mask");

    public final StringPath name = createString("name");

    public final StringPath networkIp = createString("networkIp");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public QIpPrefixList(String variable) {
        super(IpPrefixList.class, forVariable(variable));
    }

    public QIpPrefixList(Path<? extends IpPrefixList> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpPrefixList(PathMetadata metadata) {
        super(IpPrefixList.class, metadata);
    }

}

