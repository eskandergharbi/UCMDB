package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCatalog is a Querydsl query type for Catalog
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCatalog extends EntityPathBase<Catalog> {

    private static final long serialVersionUID = -1713031747L;

    public static final QCatalog catalog = new QCatalog("catalog");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath dtype = createString("dtype");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath rootId = createString("rootId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Long> version = createNumber("version", Long.class);

    public QCatalog(String variable) {
        super(Catalog.class, forVariable(variable));
    }

    public QCatalog(Path<? extends Catalog> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCatalog(PathMetadata metadata) {
        super(Catalog.class, metadata);
    }

}

