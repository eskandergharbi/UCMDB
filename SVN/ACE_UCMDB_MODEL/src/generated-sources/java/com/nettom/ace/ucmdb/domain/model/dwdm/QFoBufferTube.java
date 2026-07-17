package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFoBufferTube is a Querydsl query type for FoBufferTube
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFoBufferTube extends EntityPathBase<FoBufferTube> {

    private static final long serialVersionUID = 1045172568L;

    public static final QFoBufferTube foBufferTube = new QFoBufferTube("foBufferTube");

    public final StringPath cable = createString("cable");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QFoBufferTube(String variable) {
        super(FoBufferTube.class, forVariable(variable));
    }

    public QFoBufferTube(Path<? extends FoBufferTube> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFoBufferTube(PathMetadata metadata) {
        super(FoBufferTube.class, metadata);
    }

}

