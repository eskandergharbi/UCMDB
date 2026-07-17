package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQinQCustomerVlan is a Querydsl query type for QinQCustomerVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQinQCustomerVlan extends EntityPathBase<QinQCustomerVlan> {

    private static final long serialVersionUID = -652511008L;

    public static final QQinQCustomerVlan qinQCustomerVlan = new QQinQCustomerVlan("qinQCustomerVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customer = createString("customer");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> serviceVlan = createNumber("serviceVlan", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QQinQCustomerVlan(String variable) {
        super(QinQCustomerVlan.class, forVariable(variable));
    }

    public QQinQCustomerVlan(Path<? extends QinQCustomerVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQinQCustomerVlan(PathMetadata metadata) {
        super(QinQCustomerVlan.class, metadata);
    }

}

