package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvConfiguredRing is a Querydsl query type for InvConfiguredRing
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvConfiguredRing extends EntityPathBase<InvConfiguredRing> {

    private static final long serialVersionUID = -104441283L;

    public static final QInvConfiguredRing invConfiguredRing = new QInvConfiguredRing("invConfiguredRing");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath channelSet = createString("channelSet");

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath namedCapacity = createString("namedCapacity");

    public final StringPath neRole = createString("neRole");

    public final StringPath netStatus = createString("netStatus");

    public final NumberPath<Float> realCapacity = createNumber("realCapacity", Float.class);

    public final StringPath ringId = createString("ringId");

    public final StringPath ringName = createString("ringName");

    public final StringPath ringTechnology = createString("ringTechnology");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QInvConfiguredRing(String variable) {
        super(InvConfiguredRing.class, forVariable(variable));
    }

    public QInvConfiguredRing(Path<? extends InvConfiguredRing> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvConfiguredRing(PathMetadata metadata) {
        super(InvConfiguredRing.class, metadata);
    }

}

