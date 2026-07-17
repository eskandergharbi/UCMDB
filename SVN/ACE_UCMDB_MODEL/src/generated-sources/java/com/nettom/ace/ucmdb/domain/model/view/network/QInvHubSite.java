package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHubSite is a Querydsl query type for InvHubSite
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHubSite extends EntityPathBase<InvHubSite> {

    private static final long serialVersionUID = 903769101L;

    public static final QInvHubSite invHubSite = new QInvHubSite("invHubSite");

    public final StringPath address = createString("address");

    public final StringPath categoryName = createString("categoryName");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isHubSite = createBoolean("isHubSite");

    public final StringPath managedBy = createString("managedBy");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> onAirDate = createDateTime("onAirDate", java.time.LocalDateTime.class);

    public final StringPath parentHubSiteId = createString("parentHubSiteId");

    public final StringPath priority = createString("priority");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath versionId = createString("versionId");

    public final StringPath warehouseName = createString("warehouseName");

    public final StringPath zoneName = createString("zoneName");

    public QInvHubSite(String variable) {
        super(InvHubSite.class, forVariable(variable));
    }

    public QInvHubSite(Path<? extends InvHubSite> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHubSite(PathMetadata metadata) {
        super(InvHubSite.class, metadata);
    }

}

