package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSiteCategory is a Querydsl query type for SiteCategory
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSiteCategory extends EntityPathBase<SiteCategory> {

    private static final long serialVersionUID = -2010064319L;

    public static final QSiteCategory siteCategory = new QSiteCategory("siteCategory");

    public final QElementCategory _super = new QElementCategory(this);

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath name = _super.name;

    public QSiteCategory(String variable) {
        super(SiteCategory.class, forVariable(variable));
    }

    public QSiteCategory(Path<? extends SiteCategory> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSiteCategory(PathMetadata metadata) {
        super(SiteCategory.class, metadata);
    }

}

