package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAntennacfg is a Querydsl query type for Antennacfg
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennacfg extends EntityPathBase<Antennacfg> {

    private static final long serialVersionUID = 1643607272L;

    public static final QAntennacfg antennacfg = new QAntennacfg("antennacfg");

    public final StringPath antenna = createString("antenna");

    public final StringPath antheight = createString("antheight");

    public final StringPath bsMw = createString("bsMw");

    public final StringPath cellname = createString("cellname");

    public final StringPath cfgidx = createString("cfgidx");

    public QAntennacfg(String variable) {
        super(Antennacfg.class, forVariable(variable));
    }

    public QAntennacfg(Path<? extends Antennacfg> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAntennacfg(PathMetadata metadata) {
        super(Antennacfg.class, metadata);
    }

}

