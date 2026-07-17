package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFoStrand is a Querydsl query type for FoStrand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFoStrand extends EntityPathBase<FoStrand> {

    private static final long serialVersionUID = 784418426L;

    public static final QFoStrand foStrand = new QFoStrand("foStrand");

    public final StringPath cableTube = createString("cableTube");

    public final StringPath colorStr = createString("colorStr");

    public final StringPath id = createString("id");

    public final StringPath info = createString("info");

    public final StringPath name = createString("name");

    public final StringPath operationalStatus = createString("operationalStatus");

    public final StringPath trLinkId = createString("trLinkId");

    public QFoStrand(String variable) {
        super(FoStrand.class, forVariable(variable));
    }

    public QFoStrand(Path<? extends FoStrand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFoStrand(PathMetadata metadata) {
        super(FoStrand.class, metadata);
    }

}

