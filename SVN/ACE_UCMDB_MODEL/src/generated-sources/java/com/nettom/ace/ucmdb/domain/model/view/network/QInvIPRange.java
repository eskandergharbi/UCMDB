package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIPRange is a Querydsl query type for InvIPRange
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIPRange extends EntityPathBase<InvIPRange> {

    private static final long serialVersionUID = 717639335L;

    public static final QInvIPRange invIPRange = new QInvIPRange("invIPRange");

    public final StringPath assignedBy = createString("assignedBy");

    public final StringPath broadcastIP = createString("broadcastIP");

    public final StringPath description = createString("description");

    public final StringPath fromIp = createString("fromIp");

    public final StringPath id = createString("id");

    public final StringPath ipRange = createString("ipRange");

    public final DateTimePath<java.time.LocalDateTime> ipRangeDate = createDateTime("ipRangeDate", java.time.LocalDateTime.class);

    public final StringPath mask = createString("mask");

    public final StringPath networkIP = createString("networkIP");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeObjectId = createString("nodeObjectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus> rangeStatus = createEnum("rangeStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus.class);

    public final StringPath requester = createString("requester");

    public final StringPath role = createString("role");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath toIp = createString("toIp");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneId = createString("zoneId");

    public final StringPath zoneName = createString("zoneName");

    public final StringPath zoneObjectId = createString("zoneObjectId");

    public QInvIPRange(String variable) {
        super(InvIPRange.class, forVariable(variable));
    }

    public QInvIPRange(Path<? extends InvIPRange> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIPRange(PathMetadata metadata) {
        super(InvIPRange.class, metadata);
    }

}

