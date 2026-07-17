package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceTrailHop is a Querydsl query type for ServiceTrailHop
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceTrailHop extends EntityPathBase<ServiceTrailHop> {

    private static final long serialVersionUID = -1864471567L;

    public static final QServiceTrailHop serviceTrailHop = new QServiceTrailHop("serviceTrailHop");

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

    public final NumberPath<Integer> order = createNumber("order", Integer.class);

    public final StringPath ospConnectionId = createString("ospConnectionId");

    public final EnumPath<PairStatus> pairStatus = createEnum("pairStatus", PairStatus.class);

    public final StringPath serviceTrailId = createString("serviceTrailId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QServiceTrailHop(String variable) {
        super(ServiceTrailHop.class, forVariable(variable));
    }

    public QServiceTrailHop(Path<? extends ServiceTrailHop> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceTrailHop(PathMetadata metadata) {
        super(ServiceTrailHop.class, metadata);
    }

}

