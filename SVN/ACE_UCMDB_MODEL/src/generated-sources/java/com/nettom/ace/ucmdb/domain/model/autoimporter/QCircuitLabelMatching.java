package com.nettom.ace.ucmdb.domain.model.autoimporter;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCircuitLabelMatching is a Querydsl query type for CircuitLabelMatching
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCircuitLabelMatching extends EntityPathBase<CircuitLabelMatching> {

    private static final long serialVersionUID = -955381202L;

    public static final QCircuitLabelMatching circuitLabelMatching = new QCircuitLabelMatching("circuitLabelMatching");

    public final StringPath circuitLabel = createString("circuitLabel");

    public final StringPath id = createString("id");

    public final StringPath nodeName = createString("nodeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath routeName = createString("routeName");

    public final StringPath versionId = createString("versionId");

    public QCircuitLabelMatching(String variable) {
        super(CircuitLabelMatching.class, forVariable(variable));
    }

    public QCircuitLabelMatching(Path<? extends CircuitLabelMatching> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCircuitLabelMatching(PathMetadata metadata) {
        super(CircuitLabelMatching.class, metadata);
    }

}

