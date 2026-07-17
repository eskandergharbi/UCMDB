package com.nettom.ace.ucmdb.domain.model.view.site;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvSite is a Querydsl query type for InvSite
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvSite extends EntityPathBase<InvSite> {

    private static final long serialVersionUID = 1744090131L;

    public static final QInvSite invSite = new QInvSite("invSite");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath a1 = createString("a1");

    public final StringPath address = createString("address");

    public final NumberPath<java.math.BigDecimal> antheight = createNumber("antheight", java.math.BigDecimal.class);

    public final StringPath areaId = createString("areaId");

    public final StringPath buildingHeight = createString("buildingHeight");

    public final BooleanPath canHostDxxOrAtmSwitch = createBoolean("canHostDxxOrAtmSwitch");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath comment1 = createString("comment1");

    public final DateTimePath<java.time.LocalDateTime> d1 = createDateTime("d1", java.time.LocalDateTime.class);

    public final DateTimePath<java.time.LocalDateTime> d2 = createDateTime("d2", java.time.LocalDateTime.class);

    public final StringPath dataset = createString("dataset");

    public final StringPath demarcationTypeId = createString("demarcationTypeId");

    public final StringPath demarcationTypeName = createString("demarcationTypeName");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState> elementState = createEnum("elementState", com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState.class);

    public final StringPath elementtype = createString("elementtype");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath governorate = createString("governorate");

    public final NumberPath<java.math.BigDecimal> hopsNumber = createNumber("hopsNumber", java.math.BigDecimal.class);

    public final BooleanPath hubSite = createBoolean("hubSite");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final StringPath locowner = createString("locowner");

    public final NumberPath<Double> longitude = createNumber("longitude", Double.class);

    public final StringPath managedBy = createString("managedBy");

    public final StringPath managedByName = createString("managedByName");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath npsZoneName = createString("npsZoneName");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.util.Date> onAirDate = createDateTime("onAirDate", java.util.Date.class);

    public final StringPath owner = createString("owner");

    public final StringPath parentHubSiteID = createString("parentHubSiteID");

    public final StringPath parentHubSiteName = createString("parentHubSiteName");

    public final StringPath parentHubSiteObjectId = createString("parentHubSiteObjectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath regionType = createString("regionType");

    public final StringPath s2 = createString("s2");

    public final StringPath s4 = createString("s4");

    public final StringPath siteCategory = createString("siteCategory");

    public final StringPath siteCategoryName = createString("siteCategoryName");

    public final StringPath sitePriority = createString("sitePriority");

    public final StringPath sitePriorityName = createString("sitePriorityName");

    public final StringPath statusName = createString("statusName");

    public final StringPath subNetStatus = createString("subNetStatus");

    public final StringPath subNetStatusName = createString("subNetStatusName");

    public final NumberPath<java.math.BigDecimal> terrainused = createNumber("terrainused", java.math.BigDecimal.class);

    public final StringPath towerHeight = createString("towerHeight");

    public final StringPath type = createString("type");

    public final StringPath version = createString("version");

    public final StringPath versionId = createString("versionId");

    public final StringPath warehouseName = createString("warehouseName");

    public final StringPath warehouseObjectId = createString("warehouseObjectId");

    public final StringPath wilayah = createString("wilayah");

    public final StringPath zoneId = createString("zoneId");

    public QInvSite(String variable) {
        super(InvSite.class, forVariable(variable));
    }

    public QInvSite(Path<? extends InvSite> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvSite(PathMetadata metadata) {
        super(InvSite.class, metadata);
    }

}

