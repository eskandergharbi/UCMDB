package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCsServiceForNetwork is a Querydsl query type for CsServiceForNetwork
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCsServiceForNetwork extends EntityPathBase<CsServiceForNetwork> {

    private static final long serialVersionUID = -2047321430L;

    public static final QCsServiceForNetwork csServiceForNetwork = new QCsServiceForNetwork("csServiceForNetwork");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath service = createString("service");

    public QCsServiceForNetwork(String variable) {
        super(CsServiceForNetwork.class, forVariable(variable));
    }

    public QCsServiceForNetwork(Path<? extends CsServiceForNetwork> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCsServiceForNetwork(PathMetadata metadata) {
        super(CsServiceForNetwork.class, metadata);
    }

}

