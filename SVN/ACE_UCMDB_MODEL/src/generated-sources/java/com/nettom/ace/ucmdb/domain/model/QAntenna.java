package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAntenna is a Querydsl query type for Antenna
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntenna extends EntityPathBase<Antenna> {

    private static final long serialVersionUID = 680393212L;

    public static final QAntenna antenna = new QAntenna("antenna");

    public final StringPath dataset = createString("dataset");

    public final StringPath devidx = createString("devidx");

    public final StringPath devname = createString("devname");

    public final StringPath devtype = createString("devtype");

    public final StringPath owner = createString("owner");

    public final StringPath version = createString("version");

    public QAntenna(String variable) {
        super(Antenna.class, forVariable(variable));
    }

    public QAntenna(Path<? extends Antenna> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAntenna(PathMetadata metadata) {
        super(Antenna.class, metadata);
    }

}

