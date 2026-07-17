package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIPPrefixRecord is a Querydsl query type for InvIPPrefixRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIPPrefixRecord extends EntityPathBase<InvIPPrefixRecord> {

    private static final long serialVersionUID = -1989797332L;

    public static final QInvIPPrefixRecord invIPPrefixRecord = new QInvIPPrefixRecord("invIPPrefixRecord");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = createEnum("action", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction.class);

    public final NumberPath<Integer> cidr1 = createNumber("cidr1", Integer.class);

    public final NumberPath<Integer> cidr2 = createNumber("cidr2", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool> comparisonTool = createEnum("comparisonTool", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool.class);

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath mask = createString("mask");

    public final StringPath name = createString("name");

    public final StringPath networkIp = createString("networkIp");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public QInvIPPrefixRecord(String variable) {
        super(InvIPPrefixRecord.class, forVariable(variable));
    }

    public QInvIPPrefixRecord(Path<? extends InvIPPrefixRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIPPrefixRecord(PathMetadata metadata) {
        super(InvIPPrefixRecord.class, metadata);
    }

}

