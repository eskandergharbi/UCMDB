package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMgw is a Querydsl query type for Mgw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMgw extends EntityPathBase<Mgw> {

    private static final long serialVersionUID = -57092778L;

    public static final QMgw mgw = new QMgw("mgw");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final NumberPath<Float> maxNbErlangs = createNumber("maxNbErlangs", Float.class);

    public final NumberPath<Integer> mgwBhca = createNumber("mgwBhca", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Integer> simCallsMgw = createNumber("simCallsMgw", Integer.class);

    public final StringPath site = createString("site");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QMgw(String variable) {
        super(Mgw.class, forVariable(variable));
    }

    public QMgw(Path<? extends Mgw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMgw(PathMetadata metadata) {
        super(Mgw.class, metadata);
    }

}

