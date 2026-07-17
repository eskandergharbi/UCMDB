package com.nettom.ace.ucmdb.domain.model.common.sla;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSlaNERelation is a Querydsl query type for SlaNERelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSlaNERelation extends EntityPathBase<SlaNERelation> {

    private static final long serialVersionUID = 1296095705L;

    public static final QSlaNERelation slaNERelation = new QSlaNERelation("slaNERelation");

    public final com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation _super = new com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = _super.neType;

    public final StringPath slaConfiguration = createString("slaConfiguration");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QSlaNERelation(String variable) {
        super(SlaNERelation.class, forVariable(variable));
    }

    public QSlaNERelation(Path<? extends SlaNERelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSlaNERelation(PathMetadata metadata) {
        super(SlaNERelation.class, metadata);
    }

}

