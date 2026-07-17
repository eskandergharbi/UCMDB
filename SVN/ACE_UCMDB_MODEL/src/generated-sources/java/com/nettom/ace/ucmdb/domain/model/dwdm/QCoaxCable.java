package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoaxCable is a Querydsl query type for CoaxCable
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoaxCable extends EntityPathBase<CoaxCable> {

    private static final long serialVersionUID = -714186897L;

    public static final QCoaxCable coaxCable = new QCoaxCable("coaxCable");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath operator = createString("operator");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath workOrder = createString("workOrder");

    public QCoaxCable(String variable) {
        super(CoaxCable.class, forVariable(variable));
    }

    public QCoaxCable(Path<? extends CoaxCable> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoaxCable(PathMetadata metadata) {
        super(CoaxCable.class, metadata);
    }

}

