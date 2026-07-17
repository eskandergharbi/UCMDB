package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBsMw is a Querydsl query type for BsMw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBsMw extends EntityPathBase<BsMw> {

    private static final long serialVersionUID = -1689327358L;

    public static final QBsMw bsMw = new QBsMw("bsMw");

    public final StringPath antheight = createString("antheight");

    public final StringPath atpcPower = createString("atpcPower");

    public final StringPath cellname = createString("cellname");

    public final StringPath cfgidx = createString("cfgidx");

    public final StringPath cfglevel = createString("cfglevel");

    public final StringPath cfgtype = createString("cfgtype");

    public final StringPath chanplan = createString("chanplan");

    public final StringPath comment1 = createString("comment1");

    public final DatePath<java.util.Date> d1 = createDate("d1", java.util.Date.class);

    public final DatePath<java.util.Date> d2 = createDate("d2", java.util.Date.class);

    public final DatePath<java.util.Date> d3 = createDate("d3", java.util.Date.class);

    public final DatePath<java.util.Date> d4 = createDate("d4", java.util.Date.class);

    public final DatePath<java.util.Date> d5 = createDate("d5", java.util.Date.class);

    public final StringPath dataset = createString("dataset");

    public final StringPath degradation = createString("degradation");

    public final StringPath equipment = createString("equipment");

    public final StringPath location = createString("location");

    public final StringPath mcsobject = createString("mcsobject");

    public final StringPath owner = createString("owner");

    public final StringPath parentcfgidx = createString("parentcfgidx");

    public final StringPath parentcfgidx2 = createString("parentcfgidx2");

    public final StringPath planner = createString("planner");

    public final StringPath plotstring = createString("plotstring");

    public final StringPath power = createString("power");

    public final StringPath powerrange = createString("powerrange");

    public final StringPath rxbranchingloss = createString("rxbranchingloss");

    public final StringPath rxloss = createString("rxloss");

    public final StringPath s1 = createString("s1");

    public final StringPath s2 = createString("s2");

    public final StringPath s3 = createString("s3");

    public final StringPath s4 = createString("s4");

    public final StringPath s5 = createString("s5");

    public final StringPath s6 = createString("s6");

    public final StringPath s7 = createString("s7");

    public final StringPath s8 = createString("s8");

    public final StringPath s9 = createString("s9");

    public final StringPath TRAnAvObjective = createString("TRAnAvObjective");

    public final StringPath txbranchingloss = createString("txbranchingloss");

    public final StringPath txloss = createString("txloss");

    public final StringPath version = createString("version");

    public QBsMw(String variable) {
        super(BsMw.class, forVariable(variable));
    }

    public QBsMw(Path<? extends BsMw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBsMw(PathMetadata metadata) {
        super(BsMw.class, metadata);
    }

}

