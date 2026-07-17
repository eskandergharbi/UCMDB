package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSubscriberNERelation is a Querydsl query type for SubscriberNERelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSubscriberNERelation extends EntityPathBase<SubscriberNERelation> {

    private static final long serialVersionUID = 1560798821L;

    public static final QSubscriberNERelation subscriberNERelation = new QSubscriberNERelation("subscriberNERelation");

    public final com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation _super = new com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation(this);

    public final StringPath cabinetId = createString("cabinetId");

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

    public final StringPath portKey = createString("portKey");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subscriber = createString("subscriber");

    public final EnumPath<SubscriberNERelationType> subscriberNERelationType = createEnum("subscriberNERelationType", SubscriberNERelationType.class);

    //inherited
    public final StringPath versionId = _super.versionId;

    public QSubscriberNERelation(String variable) {
        super(SubscriberNERelation.class, forVariable(variable));
    }

    public QSubscriberNERelation(Path<? extends SubscriberNERelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSubscriberNERelation(PathMetadata metadata) {
        super(SubscriberNERelation.class, metadata);
    }

}

