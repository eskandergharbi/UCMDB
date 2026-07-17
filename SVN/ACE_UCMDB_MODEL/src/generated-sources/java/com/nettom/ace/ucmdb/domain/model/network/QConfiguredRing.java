package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QConfiguredRing is a Querydsl query type for ConfiguredRing
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QConfiguredRing extends EntityPathBase<ConfiguredRing> {

    private static final long serialVersionUID = 1544932533L;

    public static final QConfiguredRing configuredRing = new QConfiguredRing("configuredRing");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    public final EnumPath<ConfiguredRing.RingCapacity> namedCapacity = createEnum("namedCapacity", ConfiguredRing.RingCapacity.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> realCapacity = createNumber("realCapacity", Float.class);

    public final EnumPath<ConfiguredRing.RingTechnology> ringTechnology = createEnum("ringTechnology", ConfiguredRing.RingTechnology.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QConfiguredRing(String variable) {
        super(ConfiguredRing.class, forVariable(variable));
    }

    public QConfiguredRing(Path<? extends ConfiguredRing> path) {
        super(path.getType(), path.getMetadata());
    }

    public QConfiguredRing(PathMetadata metadata) {
        super(ConfiguredRing.class, metadata);
    }

}

