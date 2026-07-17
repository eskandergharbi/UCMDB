package com.nettom.ace.ucmdb.domain.model.common.customer;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCustomerNERelation is a Querydsl query type for CustomerNERelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCustomerNERelation extends EntityPathBase<CustomerNERelation> {

    private static final long serialVersionUID = 1747058341L;

    public static final QCustomerNERelation customerNERelation = new QCustomerNERelation("customerNERelation");

    public final QNeRelation _super = new QNeRelation(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customer = createString("customer");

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

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QCustomerNERelation(String variable) {
        super(CustomerNERelation.class, forVariable(variable));
    }

    public QCustomerNERelation(Path<? extends CustomerNERelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCustomerNERelation(PathMetadata metadata) {
        super(CustomerNERelation.class, metadata);
    }

}

