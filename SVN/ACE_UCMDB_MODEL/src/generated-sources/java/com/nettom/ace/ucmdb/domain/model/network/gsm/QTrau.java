package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrau is a Querydsl query type for Trau
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrau extends EntityPathBase<Trau> {

    private static final long serialVersionUID = 648941670L;

    public static final QTrau trau = new QTrau("trau");

    public final NumberPath<Float> aMarginThreshold = createNumber("aMarginThreshold", Float.class);

    public final NumberPath<Float> aterCsMarginThreshold = createNumber("aterCsMarginThreshold", Float.class);

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Long> reqNb16Kbps = createNumber("reqNb16Kbps", Long.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QTrau(String variable) {
        super(Trau.class, forVariable(variable));
    }

    public QTrau(Path<? extends Trau> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrau(PathMetadata metadata) {
        super(Trau.class, metadata);
    }

}

