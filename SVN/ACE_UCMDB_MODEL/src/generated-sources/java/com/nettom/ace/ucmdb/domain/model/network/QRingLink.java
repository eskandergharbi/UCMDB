package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRingLink is a Querydsl query type for RingLink
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRingLink extends EntityPathBase<RingLink> {

    private static final long serialVersionUID = -1794415951L;

    public static final QRingLink ringLink = new QRingLink("ringLink");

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

    public final StringPath linkId = createString("linkId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QRingLink(String variable) {
        super(RingLink.class, forVariable(variable));
    }

    public QRingLink(Path<? extends RingLink> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRingLink(PathMetadata metadata) {
        super(RingLink.class, metadata);
    }

}

