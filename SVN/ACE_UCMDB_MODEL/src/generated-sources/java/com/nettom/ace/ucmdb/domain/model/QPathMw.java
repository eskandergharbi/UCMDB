package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QPathMw is a Querydsl query type for PathMw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPathMw extends EntityPathBase<PathMw> {

    private static final long serialVersionUID = 439381526L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QPathMw pathMw = new QPathMw("pathMw");

    public final StringPath addloss = createString("addloss");

    public final StringPath atpc = createString("atpc");

    public final StringPath branching = createString("branching");

    public final StringPath bsMwByNodeidx1 = createString("bsMwByNodeidx1");

    public final StringPath bsMwByNodeidx2 = createString("bsMwByNodeidx2");

    public final StringPath callsign = createString("callsign");

    public final NumberPath<java.math.BigDecimal> capacity12 = createNumber("capacity12", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> capacity21 = createNumber("capacity21", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> channels = createNumber("channels", java.math.BigDecimal.class);

    public final StringPath comment1 = createString("comment1");

    public final StringPath comment2 = createString("comment2");

    public final StringPath configuration = createString("configuration");

    public final StringPath contactname = createString("contactname");

    public final StringPath contacttel = createString("contacttel");

    public final NumberPath<java.math.BigDecimal> dfm = createNumber("dfm", java.math.BigDecimal.class);

    public final StringPath direction = createString("direction");

    public final NumberPath<java.math.BigDecimal> distance2d = createNumber("distance2d", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> distance3d = createNumber("distance3d", java.math.BigDecimal.class);

    public final StringPath elementtype = createString("elementtype");

    public final EnumPath<HSBConfigBothEndEnum> hsbBothConfigTypeEnum = createEnum("hsbBothConfigTypeEnum", HSBConfigBothEndEnum.class);

    public final EnumPath<HSBConfigTypeEnum> hsbConfigTypeEnum = createEnum("hsbConfigTypeEnum", HSBConfigTypeEnum.class);

    public final BooleanPath isMwConfigured = createBoolean("isMwConfigured");

    public final StringPath licensee = createString("licensee");

    public final StringPath ofcomlicense = createString("ofcomlicense");

    public final StringPath operator = createString("operator");

    public final NumberPath<Double> parcCapacity = createNumber("parcCapacity", Double.class);

    public final NumberPath<Double> parcRxFrequency = createNumber("parcRxFrequency", Double.class);

    public final NumberPath<Double> parcTxFrequency = createNumber("parcTxFrequency", Double.class);

    public final StringPath parentpathidx = createString("parentpathidx");

    public final StringPath pathidx = createString("pathidx");

    public final StringPath pathowner = createString("pathowner");

    public final StringPath pathtype = createString("pathtype");

    public final StringPath pathtype2 = createString("pathtype2");

    public final StringPath planner = createString("planner");

    public final StringPath plotstring = createString("plotstring");

    public final StringPath portidx1 = createString("portidx1");

    public final StringPath portidx2 = createString("portidx2");

    public final NumberPath<Double> proposedAvailability = createNumber("proposedAvailability", Double.class);

    public final DatePath<java.util.Date> putOnServiceDate = createDate("putOnServiceDate", java.util.Date.class);

    public final NumberPath<java.math.BigDecimal> rainintensity = createNumber("rainintensity", java.math.BigDecimal.class);

    public final StringPath rbercontribution = createString("rbercontribution");

    public final StringPath revision = createString("revision");

    public final StringPath s1 = createString("s1");

    public final StringPath s10 = createString("s10");

    public final StringPath s2 = createString("s2");

    public final StringPath s3 = createString("s3");

    public final StringPath s4 = createString("s4");

    public final StringPath s5 = createString("s5");

    public final StringPath s6 = createString("s6");

    public final StringPath s7 = createString("s7");

    public final StringPath s8 = createString("s8");

    public final StringPath s9 = createString("s9");

    public final NumberPath<Integer> splittersCount = createNumber("splittersCount", Integer.class);

    public final StringPath status = createString("status");

    public final StringPath terraintype = createString("terraintype");

    public final NumberPath<java.math.BigDecimal> traffic12 = createNumber("traffic12", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> traffic21 = createNumber("traffic21", java.math.BigDecimal.class);

    public final com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink transmissionLink;

    public final StringPath unavailabilitycontribution = createString("unavailabilitycontribution");

    public final DatePath<java.util.Date> upgradedDate = createDate("upgradedDate", java.util.Date.class);

    public QPathMw(String variable) {
        this(PathMw.class, forVariable(variable), INITS);
    }

    public QPathMw(Path<? extends PathMw> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QPathMw(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QPathMw(PathMetadata metadata, PathInits inits) {
        this(PathMw.class, metadata, inits);
    }

    public QPathMw(Class<? extends PathMw> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.transmissionLink = inits.isInitialized("transmissionLink") ? new com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink(forProperty("transmissionLink"), inits.get("transmissionLink")) : null;
    }

}

