package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QJumper is a Querydsl query type for Jumper
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QJumper extends EntityPathBase<Jumper> {

    private static final long serialVersionUID = -117045374L;

    public static final QJumper jumper = new QJumper("jumper");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementNodeId = createString("elementNodeId");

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

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QJumper(String variable) {
        super(Jumper.class, forVariable(variable));
    }

    public QJumper(Path<? extends Jumper> path) {
        super(path.getType(), path.getMetadata());
    }

    public QJumper(PathMetadata metadata) {
        super(Jumper.class, metadata);
    }

}

