package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRing is a Querydsl query type for Ring
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRing extends EntityPathBase<Ring> {

    private static final long serialVersionUID = -1769725417L;

    public static final QRing ring = new QRing("ring");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> e1Capacity = createNumber("e1Capacity", Long.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Float> lanCapacity = createNumber("lanCapacity", Float.class);

    public final StringPath linksIDs = createString("linksIDs");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QRing(String variable) {
        super(Ring.class, forVariable(variable));
    }

    public QRing(Path<? extends Ring> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRing(PathMetadata metadata) {
        super(Ring.class, metadata);
    }

}

