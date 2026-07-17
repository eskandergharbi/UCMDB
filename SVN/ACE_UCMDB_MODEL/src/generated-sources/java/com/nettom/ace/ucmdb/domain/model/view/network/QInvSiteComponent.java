package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSiteComponent is a Querydsl query type for InvSiteComponent
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSiteComponent extends EntityPathBase<InvSiteComponent> {

    private static final long serialVersionUID = -1817412889L;

    public static final QInvSiteComponent invSiteComponent = new QInvSiteComponent("invSiteComponent");

    public final StringPath area = createString("area");

    public final StringPath areaWilayat = createString("areaWilayat");

    public final StringPath availability = createString("availability");

    public final StringPath coLocated = createString("coLocated");

    public final StringPath deletedBy = createString("deletedBy");

    public final DateTimePath<java.time.LocalDateTime> deletedDate = createDateTime("deletedDate", java.time.LocalDateTime.class);

    public final StringPath domain = createString("domain");

    public final StringPath family = createString("family");

    public final StringPath id = createString("id");

    public final NumberPath<Float> latitude = createNumber("latitude", Float.class);

    public final NumberPath<Float> longitude = createNumber("longitude", Float.class);

    public final StringPath managedBy = createString("managedBy");

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath neType = createString("neType");

    public final StringPath nodeTypeCategory = createString("nodeTypeCategory");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> onAirDate = createDateTime("onAirDate", java.time.LocalDateTime.class);

    public final StringPath parentLocIdx = createString("parentLocIdx");

    public final StringPath parentNodeObjectId = createString("parentNodeObjectId");

    public final StringPath priority = createString("priority");

    public final StringPath region = createString("region");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath status = createString("status");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final StringPath technology = createString("technology");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvSiteComponent(String variable) {
        super(InvSiteComponent.class, forVariable(variable));
    }

    public QInvSiteComponent(Path<? extends InvSiteComponent> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSiteComponent(PathMetadata metadata) {
        super(InvSiteComponent.class, metadata);
    }

}

