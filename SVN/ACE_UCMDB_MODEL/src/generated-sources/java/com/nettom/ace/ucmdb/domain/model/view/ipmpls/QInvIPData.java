package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvIPData is a Querydsl query type for InvIPData
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvIPData extends EntityPathBase<InvIPData> {

    private static final long serialVersionUID = 1905580775L;

    public static final QInvIPData invIPData = new QInvIPData("invIPData");

    public final StringPath assignedBy = createString("assignedBy");

    public final StringPath broadcastIP = createString("broadcastIP");

    public final StringPath description = createString("description");

    public final StringPath dumpsDescription = createString("dumpsDescription");

    public final StringPath gateway = createString("gateway");

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath ipAddress = createString("ipAddress");

    public final DateTimePath<java.time.LocalDateTime> ipDate = createDateTime("ipDate", java.time.LocalDateTime.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus> ipStatus = createEnum("ipStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus.class);

    public final StringPath mask = createString("mask");

    public final StringPath name = createString("name");

    public final StringPath networkIP = createString("networkIP");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath range = createString("range");

    public final StringPath requester = createString("requester");

    public final StringPath resultSubInterfaceIndex = createString("resultSubInterfaceIndex");

    public final StringPath role = createString("role");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlan = createString("vlan");

    public final StringPath vlanId = createString("vlanId");

    public final StringPath vpnName = createString("vpnName");

    public final StringPath zoneId = createString("zoneId");

    public final StringPath zoneName = createString("zoneName");

    public final StringPath zoneObjectId = createString("zoneObjectId");

    public QInvIPData(String variable) {
        super(InvIPData.class, forVariable(variable));
    }

    public QInvIPData(Path<? extends InvIPData> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvIPData(PathMetadata metadata) {
        super(InvIPData.class, metadata);
    }

}

