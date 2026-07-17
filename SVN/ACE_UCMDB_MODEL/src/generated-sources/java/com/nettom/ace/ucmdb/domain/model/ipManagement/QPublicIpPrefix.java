package com.nettom.ace.ucmdb.domain.model.ipManagement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPublicIpPrefix is a Querydsl query type for PublicIpPrefix
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPublicIpPrefix extends EntityPathBase<PublicIpPrefix> {

    private static final long serialVersionUID = -1529642241L;

    public static final QPublicIpPrefix publicIpPrefix = new QPublicIpPrefix("publicIpPrefix");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath detailPrefix = createString("detailPrefix");

    public final StringPath dialUp = createString("dialUp");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath freeSubnet = createString("freeSubnet");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath ip = createString("ip");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath proposalPrefix = createString("proposalPrefix");

    public final StringPath remark = createString("remark");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final DateTimePath<java.time.LocalDateTime> update = createDateTime("update", java.time.LocalDateTime.class);

    public final StringPath useful = createString("useful");

    public QPublicIpPrefix(String variable) {
        super(PublicIpPrefix.class, forVariable(variable));
    }

    public QPublicIpPrefix(Path<? extends PublicIpPrefix> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPublicIpPrefix(PathMetadata metadata) {
        super(PublicIpPrefix.class, metadata);
    }

}

