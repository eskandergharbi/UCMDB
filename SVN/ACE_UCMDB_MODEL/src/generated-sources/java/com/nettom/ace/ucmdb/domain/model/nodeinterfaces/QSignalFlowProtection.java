package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSignalFlowProtection is a Querydsl query type for SignalFlowProtection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSignalFlowProtection extends EntityPathBase<SignalFlowProtection> {

    private static final long serialVersionUID = -607518598L;

    public static final QSignalFlowProtection signalFlowProtection = new QSignalFlowProtection("signalFlowProtection");

    public final StringPath boardType = createString("boardType");

    public final StringPath equipmentModel = createString("equipmentModel");

    public final StringPath id = createString("id");

    public final BooleanPath isOdukProtection = createBoolean("isOdukProtection");

    public final BooleanPath isTransponderProtection = createBoolean("isTransponderProtection");

    public final StringPath shelfType = createString("shelfType");

    public QSignalFlowProtection(String variable) {
        super(SignalFlowProtection.class, forVariable(variable));
    }

    public QSignalFlowProtection(Path<? extends SignalFlowProtection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSignalFlowProtection(PathMetadata metadata) {
        super(SignalFlowProtection.class, metadata);
    }

}

