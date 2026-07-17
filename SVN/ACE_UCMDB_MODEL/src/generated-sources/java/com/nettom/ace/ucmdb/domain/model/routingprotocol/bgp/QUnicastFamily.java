package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUnicastFamily is a Querydsl query type for UnicastFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUnicastFamily extends EntityPathBase<UnicastFamily> {

    private static final long serialVersionUID = 375491129L;

    public static final QUnicastFamily unicastFamily = new QUnicastFamily("unicastFamily");

    public final StringPath bgpId = createString("bgpId");

    public final StringPath familyCommand = createString("familyCommand");

    public final StringPath id = createString("id");

    public final StringPath versionId = createString("versionId");

    public QUnicastFamily(String variable) {
        super(UnicastFamily.class, forVariable(variable));
    }

    public QUnicastFamily(Path<? extends UnicastFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUnicastFamily(PathMetadata metadata) {
        super(UnicastFamily.class, metadata);
    }

}

