package com.nettom.ace.ucmdb.domain.model.network.fourg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QENodeBBandwidth is a Querydsl query type for ENodeBBandwidth
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QENodeBBandwidth extends EntityPathBase<ENodeBBandwidth> {

    private static final long serialVersionUID = 1958036706L;

    public static final QENodeBBandwidth eNodeBBandwidth = new QENodeBBandwidth("eNodeBBandwidth");

    public final StringPath enodeB = createString("enodeB");

    public final StringPath id = createString("id");

    public final StringPath radioChannelBandwidth = createString("radioChannelBandwidth");

    public QENodeBBandwidth(String variable) {
        super(ENodeBBandwidth.class, forVariable(variable));
    }

    public QENodeBBandwidth(Path<? extends ENodeBBandwidth> path) {
        super(path.getType(), path.getMetadata());
    }

    public QENodeBBandwidth(PathMetadata metadata) {
        super(ENodeBBandwidth.class, metadata);
    }

}

