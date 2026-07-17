package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAbstractCircuitType is a Querydsl query type for AbstractCircuitType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAbstractCircuitType extends EntityPathBase<AbstractCircuitType> {

    private static final long serialVersionUID = 1230779002L;

    public static final QAbstractCircuitType abstractCircuitType = new QAbstractCircuitType("abstractCircuitType");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath value = createString("value");

    public QAbstractCircuitType(String variable) {
        super(AbstractCircuitType.class, forVariable(variable));
    }

    public QAbstractCircuitType(Path<? extends AbstractCircuitType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAbstractCircuitType(PathMetadata metadata) {
        super(AbstractCircuitType.class, metadata);
    }

}

