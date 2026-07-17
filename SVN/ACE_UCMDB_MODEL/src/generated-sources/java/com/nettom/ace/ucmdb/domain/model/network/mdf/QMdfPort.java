package com.nettom.ace.ucmdb.domain.model.network.mdf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMdfPort is a Querydsl query type for MdfPort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMdfPort extends EntityPathBase<MdfPort> {

    private static final long serialVersionUID = -818040886L;

    public static final QMdfPort mdfPort = new QMdfPort("mdfPort");

    public final StringPath backEndPortName = createString("backEndPortName");

    public final StringPath bsw = createString("bsw");

    public final StringPath bswPair = createString("bswPair");

    public final StringPath color = createString("color");

    public final NumberPath<Integer> columnIndex = createNumber("columnIndex", Integer.class);

    public final StringPath description = createString("description");

    public final StringPath frontEndPortName = createString("frontEndPortName");

    public final StringPath id = createString("id");

    public final StringPath magazine = createString("magazine");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath portName = createString("portName");

    public final NumberPath<Integer> rowIndex = createNumber("rowIndex", Integer.class);

    public QMdfPort(String variable) {
        super(MdfPort.class, forVariable(variable));
    }

    public QMdfPort(Path<? extends MdfPort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMdfPort(PathMetadata metadata) {
        super(MdfPort.class, metadata);
    }

}

