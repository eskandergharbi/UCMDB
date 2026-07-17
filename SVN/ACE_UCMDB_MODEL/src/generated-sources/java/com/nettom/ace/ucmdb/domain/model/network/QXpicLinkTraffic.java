package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QXpicLinkTraffic is a Querydsl query type for XpicLinkTraffic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QXpicLinkTraffic extends EntityPathBase<XpicLinkTraffic> {

    private static final long serialVersionUID = 1659660522L;

    public static final QXpicLinkTraffic xpicLinkTraffic = new QXpicLinkTraffic("xpicLinkTraffic");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeBoard1Id = createString("nodeBoard1Id");

    public final StringPath nodeBoard2Id = createString("nodeBoard2Id");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath tributary = createString("tributary");

    public final StringPath trLinkId = createString("trLinkId");

    public final StringPath versionId = createString("versionId");

    public QXpicLinkTraffic(String variable) {
        super(XpicLinkTraffic.class, forVariable(variable));
    }

    public QXpicLinkTraffic(Path<? extends XpicLinkTraffic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QXpicLinkTraffic(PathMetadata metadata) {
        super(XpicLinkTraffic.class, metadata);
    }

}

