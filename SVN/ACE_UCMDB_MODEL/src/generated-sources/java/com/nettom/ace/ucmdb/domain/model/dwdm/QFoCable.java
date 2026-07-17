package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFoCable is a Querydsl query type for FoCable
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFoCable extends EntityPathBase<FoCable> {

    private static final long serialVersionUID = 1118325065L;

    public static final QFoCable foCable = new QFoCable("foCable");

    public final QCable _super = new QCable(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    public final NumberPath<Integer> innerDuctIndex = createNumber("innerDuctIndex", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final DateTimePath<java.time.LocalDateTime> installDate = createDateTime("installDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath name = _super.name;

    public final StringPath netStatus = createString("netStatus");

    public final StringPath operator = createString("operator");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath workOrder = createString("workOrder");

    public QFoCable(String variable) {
        super(FoCable.class, forVariable(variable));
    }

    public QFoCable(Path<? extends FoCable> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFoCable(PathMetadata metadata) {
        super(FoCable.class, metadata);
    }

}

