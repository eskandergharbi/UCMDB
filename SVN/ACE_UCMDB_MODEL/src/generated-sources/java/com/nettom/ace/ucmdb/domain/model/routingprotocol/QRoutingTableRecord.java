package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRoutingTableRecord is a Querydsl query type for RoutingTableRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRoutingTableRecord extends EntityPathBase<RoutingTableRecord> {

    private static final long serialVersionUID = -22858608L;

    public static final QRoutingTableRecord routingTableRecord = new QRoutingTableRecord("routingTableRecord");

    public final NumberPath<Double> adminCost = createNumber("adminCost", Double.class);

    public final StringPath age = createString("age");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final NumberPath<Double> metric = createNumber("metric", Double.class);

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final NumberPath<Integer> recordOrder = createNumber("recordOrder", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType> routingProtocolType = createEnum("routingProtocolType", com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType.class);

    public final StringPath srcInterface = createString("srcInterface");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus> status = createEnum("status", com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus.class);

    public final StringPath versionid = createString("versionid");

    public QRoutingTableRecord(String variable) {
        super(RoutingTableRecord.class, forVariable(variable));
    }

    public QRoutingTableRecord(Path<? extends RoutingTableRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRoutingTableRecord(PathMetadata metadata) {
        super(RoutingTableRecord.class, metadata);
    }

}

