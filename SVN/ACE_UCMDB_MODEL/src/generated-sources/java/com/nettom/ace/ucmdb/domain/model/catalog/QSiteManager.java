package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSiteManager is a Querydsl query type for SiteManager
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSiteManager extends EntityPathBase<SiteManager> {

    private static final long serialVersionUID = 630242826L;

    public static final QSiteManager siteManager = new QSiteManager("siteManager");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QSiteManager(String variable) {
        super(SiteManager.class, forVariable(variable));
    }

    public QSiteManager(Path<? extends SiteManager> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSiteManager(PathMetadata metadata) {
        super(SiteManager.class, metadata);
    }

}

