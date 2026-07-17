package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSiteComponent is a Querydsl query type for SiteComponent
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSiteComponent extends EntityPathBase<SiteComponent> {

    private static final long serialVersionUID = -655828625L;

    public static final QSiteComponent siteComponent = new QSiteComponent("siteComponent");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath deletedBy = createString("deletedBy");

    public final DateTimePath<java.time.LocalDateTime> deletedDate = createDateTime("deletedDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath family = createString("family");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath managedBy = createString("managedBy");

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath nepStatus = createString("nepStatus");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath nodeTypeCategory = createString("nodeTypeCategory");

    public final StringPath nodeTypeModel = createString("nodeTypeModel");

    public final StringPath onAirDate = createString("onAirDate");

    public final StringPath parentHubSiteName = createString("parentHubSiteName");

    public final StringPath parentNode = createString("parentNode");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath sitePriority = createString("sitePriority");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath zone = createString("zone");

    public QSiteComponent(String variable) {
        super(SiteComponent.class, forVariable(variable));
    }

    public QSiteComponent(Path<? extends SiteComponent> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSiteComponent(PathMetadata metadata) {
        super(SiteComponent.class, metadata);
    }

}

