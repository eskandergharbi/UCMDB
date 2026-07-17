package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLevel1Link is a Querydsl query type for Level1Link
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLevel1Link extends EntityPathBase<Level1Link> {

    private static final long serialVersionUID = 2108066158L;

    public static final QLevel1Link level1Link = new QLevel1Link("level1Link");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath clumpKind = createString("clumpKind");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath loopId = createString("loopId");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath node1id = createString("node1id");

    public final StringPath node2id = createString("node2id");

    public final StringPath objectId = createString("objectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QLevel1Link(String variable) {
        super(Level1Link.class, forVariable(variable));
    }

    public QLevel1Link(Path<? extends Level1Link> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLevel1Link(PathMetadata metadata) {
        super(Level1Link.class, metadata);
    }

}

