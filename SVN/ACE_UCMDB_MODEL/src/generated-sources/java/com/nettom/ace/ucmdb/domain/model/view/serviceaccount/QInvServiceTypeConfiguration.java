package com.nettom.ace.ucmdb.domain.model.view.serviceaccount;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvServiceTypeConfiguration is a Querydsl query type for InvServiceTypeConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvServiceTypeConfiguration extends EntityPathBase<InvServiceTypeConfiguration> {

    private static final long serialVersionUID = 1772512516L;

    public static final QInvServiceTypeConfiguration invServiceTypeConfiguration = new QInvServiceTypeConfiguration("invServiceTypeConfiguration");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath classOfService = createString("classOfService");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology> serviceTechnology = createEnum("serviceTechnology", com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology.class);

    public final StringPath serviceType = createString("serviceType");

    public final StringPath slaConfigurationCategries = createString("slaConfigurationCategries");

    public final StringPath slaConfigurationIds = createString("slaConfigurationIds");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QInvServiceTypeConfiguration(String variable) {
        super(InvServiceTypeConfiguration.class, forVariable(variable));
    }

    public QInvServiceTypeConfiguration(Path<? extends InvServiceTypeConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvServiceTypeConfiguration(PathMetadata metadata) {
        super(InvServiceTypeConfiguration.class, metadata);
    }

}

