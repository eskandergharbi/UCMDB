package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspfNextHop is a Querydsl query type for OspfNextHop
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspfNextHop extends EntityPathBase<OspfNextHop> {

    private static final long serialVersionUID = -1634531195L;

    public static final QOspfNextHop ospfNextHop = new QOspfNextHop("ospfNextHop");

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

    public final StringPath networkIp = createString("networkIp");

    public final StringPath ospfId = createString("ospfId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Integer> weight = createNumber("weight", Integer.class);

    public QOspfNextHop(String variable) {
        super(OspfNextHop.class, forVariable(variable));
    }

    public QOspfNextHop(Path<? extends OspfNextHop> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspfNextHop(PathMetadata metadata) {
        super(OspfNextHop.class, metadata);
    }

}

