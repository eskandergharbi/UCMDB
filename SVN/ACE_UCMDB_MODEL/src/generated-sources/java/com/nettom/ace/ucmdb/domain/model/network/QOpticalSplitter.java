package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOpticalSplitter is a Querydsl query type for OpticalSplitter
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOpticalSplitter extends EntityPathBase<OpticalSplitter> {

    private static final long serialVersionUID = 1074068632L;

    public static final QOpticalSplitter opticalSplitter = new QOpticalSplitter("opticalSplitter");

    public final StringPath code = createString("code");

    public final StringPath code2 = createString("code2");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final NumberPath<Double> longitude = createNumber("longitude", Double.class);

    public final StringPath name = createString("name");

    public final StringPath newOpticalSplitter = createString("newOpticalSplitter");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType> parentType = createEnum("parentType", com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType.class);

    public final StringPath site = createString("site");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneId = createString("zoneId");

    public QOpticalSplitter(String variable) {
        super(OpticalSplitter.class, forVariable(variable));
    }

    public QOpticalSplitter(Path<? extends OpticalSplitter> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOpticalSplitter(PathMetadata metadata) {
        super(OpticalSplitter.class, metadata);
    }

}

