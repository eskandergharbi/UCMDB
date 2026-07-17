package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QLeasedLineCatalog is a Querydsl query type for LeasedLineCatalog
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLeasedLineCatalog extends EntityPathBase<LeasedLineCatalog> {

    private static final long serialVersionUID = -1847656979L;

    public static final QLeasedLineCatalog leasedLineCatalog = new QLeasedLineCatalog("leasedLineCatalog");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath catalogId = createString("catalogId");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final SetPath<LeasedLineOfferedCapacity, QLeasedLineOfferedCapacity> leasedLineOfferedCapacities = this.<LeasedLineOfferedCapacity, QLeasedLineOfferedCapacity>createSet("leasedLineOfferedCapacities", LeasedLineOfferedCapacity.class, QLeasedLineOfferedCapacity.class, PathInits.DIRECT2);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QLeasedLineCatalog(String variable) {
        super(LeasedLineCatalog.class, forVariable(variable));
    }

    public QLeasedLineCatalog(Path<? extends LeasedLineCatalog> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLeasedLineCatalog(PathMetadata metadata) {
        super(LeasedLineCatalog.class, metadata);
    }

}

