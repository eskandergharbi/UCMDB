package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRoutingProtocol is a Querydsl query type for RoutingProtocol
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QRoutingProtocol extends EntityPathBase<RoutingProtocol> {

    private static final long serialVersionUID = -1271745177L;

    public static final QRoutingProtocol routingProtocol = new QRoutingProtocol("routingProtocol");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath dumpsScript = createString("dumpsScript");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QRoutingProtocol(String variable) {
        super(RoutingProtocol.class, forVariable(variable));
    }

    public QRoutingProtocol(Path<? extends RoutingProtocol> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRoutingProtocol(PathMetadata metadata) {
        super(RoutingProtocol.class, metadata);
    }

}

