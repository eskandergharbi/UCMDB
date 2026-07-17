package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCircuitType is a Querydsl query type for CircuitType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCircuitType extends EntityPathBase<CircuitType> {

    private static final long serialVersionUID = 820595303L;

    public static final QCircuitType circuitType = new QCircuitType("circuitType");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath dType = createString("dType");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath subNetStatus = createString("subNetStatus");

    public QCircuitType(String variable) {
        super(CircuitType.class, forVariable(variable));
    }

    public QCircuitType(Path<? extends CircuitType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCircuitType(PathMetadata metadata) {
        super(CircuitType.class, metadata);
    }

}

