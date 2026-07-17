package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMfs is a Querydsl query type for Mfs
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMfs extends EntityPathBase<Mfs> {

    private static final long serialVersionUID = 575115846L;

    public static final QMfs mfs = new QMfs("mfs");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final NumberPath<Float> gbOverheadFactor = createNumber("gbOverheadFactor", Float.class);

    public final NumberPath<Long> gbReqNbPcmChanBeforeSFAlloc = createNumber("gbReqNbPcmChanBeforeSFAlloc", Long.class);

    public final StringPath id = createString("id");

    public final NumberPath<Float> loadfactor4overloadedalarms = createNumber("loadfactor4overloadedalarms", Float.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMfs(String variable) {
        super(Mfs.class, forVariable(variable));
    }

    public QMfs(Path<? extends Mfs> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMfs(PathMetadata metadata) {
        super(Mfs.class, metadata);
    }

}

