package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCircuitDetailsIdentifier is a Querydsl query type for CircuitDetailsIdentifier
 */
@Generated("com.querydsl.codegen.DefaultEmbeddableSerializer")
public class QCircuitDetailsIdentifier extends BeanPath<CircuitDetailsIdentifier> {

    private static final long serialVersionUID = -799818231L;

    public static final QCircuitDetailsIdentifier circuitDetailsIdentifier = new QCircuitDetailsIdentifier("circuitDetailsIdentifier");

    public final EnumPath<CramerCircuitDetails.CircuitTechnology> circuitTechnology = createEnum("circuitTechnology", CramerCircuitDetails.CircuitTechnology.class);

    public final StringPath pieceId = createString("pieceId");

    public final StringPath rootCircuitName = createString("rootCircuitName");

    public final EnumPath<CramerCircuitDetails.RouteSpec> routeSpec = createEnum("routeSpec", CramerCircuitDetails.RouteSpec.class);

    public QCircuitDetailsIdentifier(String variable) {
        super(CircuitDetailsIdentifier.class, forVariable(variable));
    }

    public QCircuitDetailsIdentifier(Path<? extends CircuitDetailsIdentifier> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCircuitDetailsIdentifier(PathMetadata metadata) {
        super(CircuitDetailsIdentifier.class, metadata);
    }

}

