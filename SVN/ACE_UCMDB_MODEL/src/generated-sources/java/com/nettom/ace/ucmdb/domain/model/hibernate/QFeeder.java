package com.nettom.ace.ucmdb.domain.model.hibernate;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFeeder is a Querydsl query type for Feeder
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFeeder extends EntityPathBase<Feeder> {

    private static final long serialVersionUID = 267204750L;

    public static final QFeeder feeder = new QFeeder("feeder");

    public final StringPath catalog = createString("catalog");

    public final StringPath chplanidx = createString("chplanidx");

    public final StringPath comment1 = createString("comment1");

    public final DatePath<java.util.Date> d1 = createDate("d1", java.util.Date.class);

    public final DatePath<java.util.Date> d2 = createDate("d2", java.util.Date.class);

    public final DatePath<java.util.Date> d3 = createDate("d3", java.util.Date.class);

    public final DatePath<java.util.Date> d4 = createDate("d4", java.util.Date.class);

    public final DatePath<java.util.Date> d5 = createDate("d5", java.util.Date.class);

    public final StringPath dataset = createString("dataset");

    public final StringPath devidx = createString("devidx");

    public final StringPath devname = createString("devname");

    public final StringPath devtype = createString("devtype");

    public final StringPath feederloss = createString("feederloss");

    public final NumberPath<java.math.BigDecimal> frequband = createNumber("frequband", java.math.BigDecimal.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath owner = createString("owner");

    public final StringPath parentdevidx = createString("parentdevidx");

    public final StringPath s1 = createString("s1");

    public final StringPath s2 = createString("s2");

    public final StringPath s3 = createString("s3");

    public final StringPath s4 = createString("s4");

    public final StringPath s5 = createString("s5");

    public final StringPath subtype = createString("subtype");

    public final StringPath version = createString("version");

    public QFeeder(String variable) {
        super(Feeder.class, forVariable(variable));
    }

    public QFeeder(Path<? extends Feeder> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFeeder(PathMetadata metadata) {
        super(Feeder.class, metadata);
    }

}

