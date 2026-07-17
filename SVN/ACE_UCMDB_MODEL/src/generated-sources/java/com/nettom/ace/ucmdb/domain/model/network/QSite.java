package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSite is a Querydsl query type for Site
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSite extends EntityPathBase<Site> {

    private static final long serialVersionUID = -1769695442L;

    public static final QSite site = new QSite("site");

    public final StringPath a1 = createString("a1");

    public final StringPath address = createString("address");

    public final NumberPath<java.math.BigDecimal> antheight = createNumber("antheight", java.math.BigDecimal.class);

    public final StringPath buildingHeight = createString("buildingHeight");

    public final BooleanPath canHostDxxOrAtmSwitch = createBoolean("canHostDxxOrAtmSwitch");

    public final StringPath comment1 = createString("comment1");

    public final DateTimePath<java.time.LocalDateTime> d1 = createDateTime("d1", java.time.LocalDateTime.class);

    public final DateTimePath<java.time.LocalDateTime> d2 = createDateTime("d2", java.time.LocalDateTime.class);

    public final StringPath dataset = createString("dataset");

    public final StringPath demarcationType = createString("demarcationType");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState> elementState = createEnum("elementState", com.nettom.ace.ucmdb.domain.model.UserTypes.ElementState.class);

    public final StringPath elementtype = createString("elementtype");

    public final StringPath exchangeCode = createString("exchangeCode");

    // custom
    public final com.querydsl.spatial.locationtech.jts.JTSPointPath geometry = new com.querydsl.spatial.locationtech.jts.JTSPointPath(forProperty("geometry"));

    public final NumberPath<java.math.BigDecimal> hopsNumber = createNumber("hopsNumber", java.math.BigDecimal.class);

    public final BooleanPath hubSite = createBoolean("hubSite");

    public final StringPath id = createString("id");

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final StringPath locowner = createString("locowner");

    public final NumberPath<Double> longitude = createNumber("longitude", Double.class);

    public final StringPath managedBy = createString("managedBy");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.util.Date> onAirDate = createDateTime("onAirDate", java.util.Date.class);

    public final StringPath owner = createString("owner");

    public final StringPath parentHubSiteID = createString("parentHubSiteID");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath regionType = createString("regionType");

    public final StringPath s2 = createString("s2");

    public final StringPath s4 = createString("s4");

    public final StringPath siteCategory = createString("siteCategory");

    public final StringPath sitePriority = createString("sitePriority");

    public final NumberPath<java.math.BigDecimal> terrainused = createNumber("terrainused", java.math.BigDecimal.class);

    public final StringPath towerHeight = createString("towerHeight");

    public final StringPath type = createString("type");

    public final StringPath version = createString("version");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneId = createString("zoneId");

    public QSite(String variable) {
        super(Site.class, forVariable(variable));
    }

    public QSite(Path<? extends Site> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSite(PathMetadata metadata) {
        super(Site.class, metadata);
    }

}

