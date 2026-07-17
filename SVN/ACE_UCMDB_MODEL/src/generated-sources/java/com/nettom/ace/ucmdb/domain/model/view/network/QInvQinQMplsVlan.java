package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvQinQMplsVlan is a Querydsl query type for InvQinQMplsVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvQinQMplsVlan extends EntityPathBase<InvQinQMplsVlan> {

    private static final long serialVersionUID = -1642573257L;

    public static final QInvQinQMplsVlan invQinQMplsVlan = new QInvQinQMplsVlan("invQinQMplsVlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accountNb = createString("accountNb");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ActivationStatus> activationStatus = createEnum("activationStatus", com.nettom.ace.ucmdb.domain.model.ActivationStatus.class);

    public final StringPath bwId = createString("bwId");

    public final StringPath bwName = createString("bwName");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath connectionType = createString("connectionType");

    public final StringPath customer = createString("customer");

    public final StringPath customerName = createString("customerName");

    public final StringPath exchange = createString("exchange");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> importDate = createDateTime("importDate", java.time.LocalDateTime.class);

    public final StringPath importedBy = createString("importedBy");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath netStatus = createString("netStatus");

    public final StringPath remark = createString("remark");

    public final StringPath serviceAccount = createString("serviceAccount");

    public final StringPath serviceBandwidth = createString("serviceBandwidth");

    public final StringPath serviceBandwidthStatus = createString("serviceBandwidthStatus");

    public final NumberPath<Integer> serviceVlan = createNumber("serviceVlan", Integer.class);

    public final StringPath siteComment = createString("siteComment");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final StringPath versionId = createString("versionId");

    public final DateTimePath<java.time.LocalDateTime> vlanCreatedDate = createDateTime("vlanCreatedDate", java.time.LocalDateTime.class);

    public QInvQinQMplsVlan(String variable) {
        super(InvQinQMplsVlan.class, forVariable(variable));
    }

    public QInvQinQMplsVlan(Path<? extends InvQinQMplsVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvQinQMplsVlan(PathMetadata metadata) {
        super(InvQinQMplsVlan.class, metadata);
    }

}

