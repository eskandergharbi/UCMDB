package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPassiveCatalog is a Querydsl query type for PassiveCatalog
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPassiveCatalog extends EntityPathBase<PassiveCatalog> {

    private static final long serialVersionUID = 2035756612L;

    public static final QPassiveCatalog passiveCatalog = new QPassiveCatalog("passiveCatalog");

    public final QAbstractPassiveElement _super = new QAbstractPassiveElement(this);

    //inherited
    public final StringPath category = _super.category;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath manufacturer = createString("manufacturer");

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QPassiveCatalog(String variable) {
        super(PassiveCatalog.class, forVariable(variable));
    }

    public QPassiveCatalog(Path<? extends PassiveCatalog> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPassiveCatalog(PathMetadata metadata) {
        super(PassiveCatalog.class, metadata);
    }

}

