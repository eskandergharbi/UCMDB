package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSignalFlow is a Querydsl query type for SignalFlow
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSignalFlow extends EntityPathBase<SignalFlow> {

    private static final long serialVersionUID = 167364289L;

    public static final QSignalFlow signalFlow = new QSignalFlow("signalFlow");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath interface1Id = createString("interface1Id");

    public final StringPath interface2Id = createString("interface2Id");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath possibilityId = createString("possibilityId");

    public final EnumPath<SignalFlowRole> signalFlowRole = createEnum("signalFlowRole", SignalFlowRole.class);

    public final StringPath versionId = createString("versionId");

    public QSignalFlow(String variable) {
        super(SignalFlow.class, forVariable(variable));
    }

    public QSignalFlow(Path<? extends SignalFlow> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSignalFlow(PathMetadata metadata) {
        super(SignalFlow.class, metadata);
    }

}

