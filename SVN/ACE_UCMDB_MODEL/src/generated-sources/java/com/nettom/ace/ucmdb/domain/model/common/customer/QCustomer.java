package com.nettom.ace.ucmdb.domain.model.common.customer;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCustomer is a Querydsl query type for Customer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCustomer extends EntityPathBase<Customer> {

    private static final long serialVersionUID = 63634514L;

    public static final QCustomer customer = new QCustomer("customer");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.view.CustomerCategory> customerCategory = createEnum("customerCategory", com.nettom.ace.ucmdb.domain.model.view.CustomerCategory.class);

    public final EnumPath<CustomerGroup> customerGroup = createEnum("customerGroup", CustomerGroup.class);

    public final StringPath customerId = createString("customerId");

    public final StringPath customerName = createString("customerName");

    public final StringPath description = createString("description");

    public final StringPath email = createString("email");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fisrtName = createString("fisrtName");

    public final BooleanPath hasSla = createBoolean("hasSla");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath lastName = createString("lastName");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath phones = createString("phones");

    public final BooleanPath reportsIncluded = createBoolean("reportsIncluded");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QCustomer(String variable) {
        super(Customer.class, forVariable(variable));
    }

    public QCustomer(Path<? extends Customer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCustomer(PathMetadata metadata) {
        super(Customer.class, metadata);
    }

}

