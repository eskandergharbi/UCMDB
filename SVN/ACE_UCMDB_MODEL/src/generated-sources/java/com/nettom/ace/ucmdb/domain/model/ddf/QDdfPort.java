package com.nettom.ace.ucmdb.domain.model.ddf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDdfPort is a Querydsl query type for DdfPort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDdfPort extends EntityPathBase<DdfPort> {

    private static final long serialVersionUID = -2119811464L;

    public static final QDdfPort ddfPort = new QDdfPort("ddfPort");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath color = createString("color");

    public final NumberPath<Integer> columnIndex = createNumber("columnIndex", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath magazine = createString("magazine");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeInterface = createString("nodeInterface");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath portName = createString("portName");

    public final NumberPath<Integer> rowIndex = createNumber("rowIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QDdfPort(String variable) {
        super(DdfPort.class, forVariable(variable));
    }

    public QDdfPort(Path<? extends DdfPort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDdfPort(PathMetadata metadata) {
        super(DdfPort.class, metadata);
    }

}

