package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvWdm is a Querydsl query type for InvWdm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvWdm extends EntityPathBase<InvWdm> {

    private static final long serialVersionUID = 783913457L;

    public static final QInvWdm invWdm = new QInvWdm("invWdm");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath domainId = createString("domainId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isAutoCreated = createBoolean("isAutoCreated");

    public final BooleanPath isisRoutingAbility = createBoolean("isisRoutingAbility");

    public final BooleanPath isTunnelNode = createBoolean("isTunnelNode");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Long> maxe1Vc12CrossConnection = createNumber("maxe1Vc12CrossConnection", Long.class);

    public final NumberPath<Long> maxMbpsSwitching = createNumber("maxMbpsSwitching", Long.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final NumberPath<Long> maxVc4CrossConnection = createNumber("maxVc4CrossConnection", Long.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final BooleanPath ospfRoutingAbility = createBoolean("ospfRoutingAbility");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final BooleanPath routingTableAbility = createBoolean("routingTableAbility");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final BooleanPath staticRoutingAbility = createBoolean("staticRoutingAbility");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvWdm(String variable) {
        super(InvWdm.class, forVariable(variable));
    }

    public QInvWdm(Path<? extends InvWdm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvWdm(PathMetadata metadata) {
        super(InvWdm.class, metadata);
    }

}

