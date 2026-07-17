package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMplsVlan is a Querydsl query type for MplsVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMplsVlan extends EntityPathBase<MplsVlan> {

    private static final long serialVersionUID = 193850385L;

    public static final QMplsVlan mplsVlan = new QMplsVlan("mplsVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bandwidthId = createString("bandwidthId");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath connectionType = createString("connectionType");

    public final StringPath customerId = createString("customerId");

    public final StringPath exchange = createString("exchange");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Long> innerVlan = createNumber("innerVlan", Long.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccountId = createString("serviceAccountId");

    public final NumberPath<Long> serviceVlan = createNumber("serviceVlan", Long.class);

    public final StringPath siteComment = createString("siteComment");

    public final StringPath siteName = createString("siteName");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionName = createString("versionName");

    public QMplsVlan(String variable) {
        super(MplsVlan.class, forVariable(variable));
    }

    public QMplsVlan(Path<? extends MplsVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMplsVlan(PathMetadata metadata) {
        super(MplsVlan.class, metadata);
    }

}

