package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSitePriority is a Querydsl query type for SitePriority
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSitePriority extends EntityPathBase<SitePriority> {

    private static final long serialVersionUID = 1068930791L;

    public static final QSitePriority sitePriority = new QSitePriority("sitePriority");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QSitePriority(String variable) {
        super(SitePriority.class, forVariable(variable));
    }

    public QSitePriority(Path<? extends SitePriority> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSitePriority(PathMetadata metadata) {
        super(SitePriority.class, metadata);
    }

}

