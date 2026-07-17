package com.nettom.ace.ucmdb.domain.model.network.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPointCode is a Querydsl query type for PointCode
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPointCode extends EntityPathBase<PointCode> {

    private static final long serialVersionUID = 1517018993L;

    public static final QPointCode pointCode = new QPointCode("pointCode");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> decValue = createNumber("decValue", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath participant = createString("participant");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QPointCode(String variable) {
        super(PointCode.class, forVariable(variable));
    }

    public QPointCode(Path<? extends PointCode> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPointCode(PathMetadata metadata) {
        super(PointCode.class, metadata);
    }

}

