package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMplsWoObject is a Querydsl query type for MplsWoObject
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QMplsWoObject extends EntityPathBase<MplsWoObject> {

    private static final long serialVersionUID = -2107293464L;

    public static final QMplsWoObject mplsWoObject = new QMplsWoObject("mplsWoObject");

    public final QFollowed _super = new QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath requestId = createString("requestId");

    public final StringPath submitter = createString("submitter");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath woStatusDescription = createString("woStatusDescription");

    public QMplsWoObject(String variable) {
        super(MplsWoObject.class, forVariable(variable));
    }

    public QMplsWoObject(Path<? extends MplsWoObject> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMplsWoObject(PathMetadata metadata) {
        super(MplsWoObject.class, metadata);
    }

}

