package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOperator is a Querydsl query type for Operator
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOperator extends EntityPathBase<Operator> {

    private static final long serialVersionUID = -395911093L;

    public static final QOperator operator = new QOperator("operator");

    public final QFollowed _super = new QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath color = createString("color");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isDefault = createBoolean("isDefault");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QOperator(String variable) {
        super(Operator.class, forVariable(variable));
    }

    public QOperator(Path<? extends Operator> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOperator(PathMetadata metadata) {
        super(Operator.class, metadata);
    }

}

