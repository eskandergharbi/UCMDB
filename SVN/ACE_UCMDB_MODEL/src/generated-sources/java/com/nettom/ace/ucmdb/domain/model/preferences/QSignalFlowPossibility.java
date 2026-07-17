package com.nettom.ace.ucmdb.domain.model.preferences;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QSignalFlowPossibility is a Querydsl query type for SignalFlowPossibility
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSignalFlowPossibility extends EntityPathBase<SignalFlowPossibility> {

    private static final long serialVersionUID = -1368897632L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QSignalFlowPossibility signalFlowPossibility = new QSignalFlowPossibility("signalFlowPossibility");

    public final com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QBoardFamily boardFamily1;

    public final com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QBoardFamily boardFamily2;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.SignalFlowDirection> direction = createEnum("direction", com.nettom.ace.ucmdb.domain.model.UserTypes.SignalFlowDirection.class);

    public final StringPath id = createString("id");

    public final StringPath nextSignalFlowPossibility = createString("nextSignalFlowPossibility");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType> portType1 = createEnum("portType1", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType> portType2 = createEnum("portType2", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType.class);

    public QSignalFlowPossibility(String variable) {
        this(SignalFlowPossibility.class, forVariable(variable), INITS);
    }

    public QSignalFlowPossibility(Path<? extends SignalFlowPossibility> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QSignalFlowPossibility(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QSignalFlowPossibility(PathMetadata metadata, PathInits inits) {
        this(SignalFlowPossibility.class, metadata, inits);
    }

    public QSignalFlowPossibility(Class<? extends SignalFlowPossibility> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.boardFamily1 = inits.isInitialized("boardFamily1") ? new com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QBoardFamily(forProperty("boardFamily1")) : null;
        this.boardFamily2 = inits.isInitialized("boardFamily2") ? new com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QBoardFamily(forProperty("boardFamily2")) : null;
    }

}

