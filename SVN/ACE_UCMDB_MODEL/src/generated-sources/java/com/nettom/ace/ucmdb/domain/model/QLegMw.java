package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLegMw is a Querydsl query type for LegMw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLegMw extends EntityPathBase<LegMw> {

    private static final long serialVersionUID = -820698607L;

    public static final QLegMw legMw = new QLegMw("legMw");

    public final StringPath addloss = createString("addloss");

    public final StringPath branching = createString("branching");

    public final StringPath bsMwByNodeidx1 = createString("bsMwByNodeidx1");

    public final StringPath bsMwByNodeidx2 = createString("bsMwByNodeidx2");

    public final StringPath callsign = createString("callsign");

    public final NumberPath<java.math.BigDecimal> capacity12 = createNumber("capacity12", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> capacity21 = createNumber("capacity21", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> channels = createNumber("channels", java.math.BigDecimal.class);

    public final StringPath comment1 = createString("comment1");

    public final StringPath configuration = createString("configuration");

    public final StringPath contactname = createString("contactname");

    public final StringPath contacttel = createString("contacttel");

    public final StringPath dataset = createString("dataset");

    public final NumberPath<java.math.BigDecimal> dfm = createNumber("dfm", java.math.BigDecimal.class);

    public final StringPath direction = createString("direction");

    public final NumberPath<java.math.BigDecimal> distance2d = createNumber("distance2d", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> distance3d = createNumber("distance3d", java.math.BigDecimal.class);

    public final StringPath elementid = createString("elementid");

    public final StringPath elementtype = createString("elementtype");

    public final StringPath licensee = createString("licensee");

    public final StringPath operator = createString("operator");

    public final StringPath owner = createString("owner");

    public final StringPath pathidx = createString("pathidx");

    public final StringPath pathMw = createString("pathMw");

    public final StringPath pathname = createString("pathname");

    public final StringPath pathowner = createString("pathowner");

    public final StringPath pathtype = createString("pathtype");

    public final StringPath pathtype2 = createString("pathtype2");

    public final StringPath planner = createString("planner");

    public final StringPath plotstring = createString("plotstring");

    public final StringPath portidx1 = createString("portidx1");

    public final StringPath portidx2 = createString("portidx2");

    public final NumberPath<java.math.BigDecimal> rainintensity = createNumber("rainintensity", java.math.BigDecimal.class);

    public final StringPath rbercontribution = createString("rbercontribution");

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

    public final StringPath terraintype = createString("terraintype");

    public final NumberPath<java.math.BigDecimal> traffic12 = createNumber("traffic12", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> traffic21 = createNumber("traffic21", java.math.BigDecimal.class);

    public final StringPath unavailabilitycontribution = createString("unavailabilitycontribution");

    public final StringPath version = createString("version");

    public QLegMw(String variable) {
        super(LegMw.class, forVariable(variable));
    }

    public QLegMw(Path<? extends LegMw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLegMw(PathMetadata metadata) {
        super(LegMw.class, metadata);
    }

}

