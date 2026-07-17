package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQinQMplsVlan is a Querydsl query type for QinQMplsVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQinQMplsVlan extends EntityPathBase<QinQMplsVlan> {

    private static final long serialVersionUID = -7591700L;

    public static final QQinQMplsVlan qinQMplsVlan = new QQinQMplsVlan("qinQMplsVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath bandwidth = createString("bandwidth");

    public final StringPath bandwidthStatus = createString("bandwidthStatus");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath connectionType = createString("connectionType");

    public final StringPath customerVlan = createString("customerVlan");

    public final StringPath exchange = createString("exchange");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath siteComment = createString("siteComment");

    public final StringPath siteId = createString("siteId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final DateTimePath<java.time.LocalDateTime> vlanCreateDate = createDateTime("vlanCreateDate", java.time.LocalDateTime.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> vlanStatus = createEnum("vlanStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public QQinQMplsVlan(String variable) {
        super(QinQMplsVlan.class, forVariable(variable));
    }

    public QQinQMplsVlan(Path<? extends QinQMplsVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQinQMplsVlan(PathMetadata metadata) {
        super(QinQMplsVlan.class, metadata);
    }

}

