package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvAccessListRecord is a Querydsl query type for InvAccessListRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvAccessListRecord extends EntityPathBase<InvAccessListRecord> {

    private static final long serialVersionUID = 213843093L;

    public static final QInvAccessListRecord invAccessListRecord = new QInvAccessListRecord("invAccessListRecord");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction> action = createEnum("action", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction.class);

    public final StringPath description = createString("description");

    public final StringPath destCompareTool = createString("destCompareTool");

    public final StringPath destIp = createString("destIp");

    public final StringPath destMask = createString("destMask");

    public final StringPath destPort = createString("destPort");

    public final StringPath dType = createString("dType");

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    public final BooleanPath isAny = createBoolean("isAny");

    public final BooleanPath isDestAny = createBoolean("isDestAny");

    public final StringPath log = createString("log");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath options = createString("options");

    public final StringPath protocol = createString("protocol");

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    public final StringPath srcCompareTool = createString("srcCompareTool");

    public final StringPath srcIp = createString("srcIp");

    public final StringPath srcMask = createString("srcMask");

    public final StringPath srcPort = createString("srcPort");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionId = createString("versionId");

    public QInvAccessListRecord(String variable) {
        super(InvAccessListRecord.class, forVariable(variable));
    }

    public QInvAccessListRecord(Path<? extends InvAccessListRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvAccessListRecord(PathMetadata metadata) {
        super(InvAccessListRecord.class, metadata);
    }

}

