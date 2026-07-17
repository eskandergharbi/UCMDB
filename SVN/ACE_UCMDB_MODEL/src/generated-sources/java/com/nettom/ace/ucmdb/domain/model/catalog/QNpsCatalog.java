package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNpsCatalog is a Querydsl query type for NpsCatalog
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNpsCatalog extends EntityPathBase<NpsCatalog> {

    private static final long serialVersionUID = 2050417604L;

    public static final QNpsCatalog npsCatalog = new QNpsCatalog("npsCatalog");

    public final QCatalog _super = new QCatalog(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath dtype = _super.dtype;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath rootId = _super.rootId;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final NumberPath<Long> version = _super.version;

    public QNpsCatalog(String variable) {
        super(NpsCatalog.class, forVariable(variable));
    }

    public QNpsCatalog(Path<? extends NpsCatalog> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNpsCatalog(PathMetadata metadata) {
        super(NpsCatalog.class, metadata);
    }

}

