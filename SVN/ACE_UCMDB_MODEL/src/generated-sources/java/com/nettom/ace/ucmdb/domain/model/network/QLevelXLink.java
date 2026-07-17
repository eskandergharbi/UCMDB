package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLevelXLink is a Querydsl query type for LevelXLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLevelXLink extends EntityPathBase<LevelXLink> {

    private static final long serialVersionUID = 2144083477L;

    public static final QLevelXLink levelXLink = new QLevelXLink("levelXLink");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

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

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final StringPath site1id = createString("site1id");

    public final StringPath site2id = createString("site2id");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QLevelXLink(String variable) {
        super(LevelXLink.class, forVariable(variable));
    }

    public QLevelXLink(Path<? extends LevelXLink> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLevelXLink(PathMetadata metadata) {
        super(LevelXLink.class, metadata);
    }

}

