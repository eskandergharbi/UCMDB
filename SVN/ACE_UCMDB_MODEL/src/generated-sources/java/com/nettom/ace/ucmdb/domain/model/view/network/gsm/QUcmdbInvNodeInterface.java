package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUcmdbInvNodeInterface is a Querydsl query type for UcmdbInvNodeInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUcmdbInvNodeInterface extends EntityPathBase<UcmdbInvNodeInterface> {

    private static final long serialVersionUID = -1744837996L;

    public static final QUcmdbInvNodeInterface ucmdbInvNodeInterface = new QUcmdbInvNodeInterface("ucmdbInvNodeInterface");

    public final StringPath id = createString("id");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath versionId = createString("versionId");

    public QUcmdbInvNodeInterface(String variable) {
        super(UcmdbInvNodeInterface.class, forVariable(variable));
    }

    public QUcmdbInvNodeInterface(Path<? extends UcmdbInvNodeInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUcmdbInvNodeInterface(PathMetadata metadata) {
        super(UcmdbInvNodeInterface.class, metadata);
    }

}

