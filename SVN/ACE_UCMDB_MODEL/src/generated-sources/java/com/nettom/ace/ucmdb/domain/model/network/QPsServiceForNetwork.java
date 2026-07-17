package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPsServiceForNetwork is a Querydsl query type for PsServiceForNetwork
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPsServiceForNetwork extends EntityPathBase<PsServiceForNetwork> {

    private static final long serialVersionUID = 1452989232L;

    public static final QPsServiceForNetwork psServiceForNetwork = new QPsServiceForNetwork("psServiceForNetwork");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath network = createString("network");

    public final StringPath service = createString("service");

    public QPsServiceForNetwork(String variable) {
        super(PsServiceForNetwork.class, forVariable(variable));
    }

    public QPsServiceForNetwork(Path<? extends PsServiceForNetwork> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPsServiceForNetwork(PathMetadata metadata) {
        super(PsServiceForNetwork.class, metadata);
    }

}

