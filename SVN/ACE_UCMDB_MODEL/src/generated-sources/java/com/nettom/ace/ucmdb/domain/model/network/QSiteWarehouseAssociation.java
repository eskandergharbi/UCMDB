package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSiteWarehouseAssociation is a Querydsl query type for SiteWarehouseAssociation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSiteWarehouseAssociation extends EntityPathBase<SiteWarehouseAssociation> {

    private static final long serialVersionUID = 171993612L;

    public static final QSiteWarehouseAssociation siteWarehouseAssociation = new QSiteWarehouseAssociation("siteWarehouseAssociation");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final StringPath versionName = createString("versionName");

    public final StringPath warehouseName = createString("warehouseName");

    public final StringPath warehouseObjectId = createString("warehouseObjectId");

    public QSiteWarehouseAssociation(String variable) {
        super(SiteWarehouseAssociation.class, forVariable(variable));
    }

    public QSiteWarehouseAssociation(Path<? extends SiteWarehouseAssociation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSiteWarehouseAssociation(PathMetadata metadata) {
        super(SiteWarehouseAssociation.class, metadata);
    }

}

