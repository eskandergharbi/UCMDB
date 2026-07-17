package com.nettom.ace.ucmdb.domain.model.odf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOdfPort is a Querydsl query type for OdfPort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOdfPort extends EntityPathBase<OdfPort> {

    private static final long serialVersionUID = 761165966L;

    public static final QOdfPort odfPort = new QOdfPort("odfPort");

    public final StringPath atbLatitude = createString("atbLatitude");

    public final StringPath atbLongitude = createString("atbLongitude");

    public final StringPath atbName = createString("atbName");

    public final StringPath atbSize = createString("atbSize");

    public final StringPath backEndPortName = createString("backEndPortName");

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

    public QOdfPort(String variable) {
        super(OdfPort.class, forVariable(variable));
    }

    public QOdfPort(Path<? extends OdfPort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOdfPort(PathMetadata metadata) {
        super(OdfPort.class, metadata);
    }

}

