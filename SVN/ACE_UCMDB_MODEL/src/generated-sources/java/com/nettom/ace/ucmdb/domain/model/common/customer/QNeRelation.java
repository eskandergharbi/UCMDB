package com.nettom.ace.ucmdb.domain.model.common.customer;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNeRelation is a Querydsl query type for NeRelation
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QNeRelation extends EntityPathBase<NeRelation> {

    private static final long serialVersionUID = -191302585L;

    public static final QNeRelation neRelation = new QNeRelation("neRelation");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath neId = createString("neId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = createEnum("neType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QNeRelation(String variable) {
        super(NeRelation.class, forVariable(variable));
    }

    public QNeRelation(Path<? extends NeRelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNeRelation(PathMetadata metadata) {
        super(NeRelation.class, metadata);
    }

}

