package com.nettom.ace.ucmdb.domain.model.customer;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCustomer is a Querydsl query type for InvCustomer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCustomer extends EntityPathBase<InvCustomer> {

    private static final long serialVersionUID = -532070970L;

    public static final QInvCustomer invCustomer = new QInvCustomer("invCustomer");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.view.CustomerCategory> customerCategory = createEnum("customerCategory", com.nettom.ace.ucmdb.domain.model.view.CustomerCategory.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.customer.CustomerGroup> customerGroup = createEnum("customerGroup", com.nettom.ace.ucmdb.domain.model.common.customer.CustomerGroup.class);

    public final StringPath customerId = createString("customerId");

    public final StringPath customerName = createString("customerName");

    public final StringPath description = createString("description");

    public final StringPath email = createString("email");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath fisrtName = createString("fisrtName");

    public final BooleanPath hasSla = createBoolean("hasSla");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath lastName = createString("lastName");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath phones = createString("phones");

    public final BooleanPath reportsIncluded = createBoolean("reportsIncluded");

    public final StringPath subNetStatus = createString("subNetStatus");

    public QInvCustomer(String variable) {
        super(InvCustomer.class, forVariable(variable));
    }

    public QInvCustomer(Path<? extends InvCustomer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCustomer(PathMetadata metadata) {
        super(InvCustomer.class, metadata);
    }

}

