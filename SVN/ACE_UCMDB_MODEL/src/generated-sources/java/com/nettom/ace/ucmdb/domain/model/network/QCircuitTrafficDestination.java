package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCircuitTrafficDestination is a Querydsl query type for CircuitTrafficDestination
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCircuitTrafficDestination extends EntityPathBase<CircuitTrafficDestination> {

    private static final long serialVersionUID = 206871571L;

    public static final QCircuitTrafficDestination circuitTrafficDestination = new QCircuitTrafficDestination("circuitTrafficDestination");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath versionId = createString("versionId");

    public QCircuitTrafficDestination(String variable) {
        super(CircuitTrafficDestination.class, forVariable(variable));
    }

    public QCircuitTrafficDestination(Path<? extends CircuitTrafficDestination> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCircuitTrafficDestination(PathMetadata metadata) {
        super(CircuitTrafficDestination.class, metadata);
    }

}

